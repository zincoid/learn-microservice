package com.zincoid.gateway.filter;

import com.zincoid.common.exception.UnauthorizedException;
import com.zincoid.gateway.config.AuthProperties;
import com.zincoid.gateway.utils.JwtTool;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.stereotype.Component;
import org.springframework.util.AntPathMatcher;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.Objects;

@Component
@RequiredArgsConstructor
@Slf4j
public class AuthGlobalFilter implements GlobalFilter, Ordered {  // Filter 方式1 GlobalFilter

    private final AuthProperties authProperties;
    private final JwtTool jwtTool;
    private final AntPathMatcher antPathMatcher = new AntPathMatcher();

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        String ip = Objects.requireNonNull(exchange.getRequest().getRemoteAddress()).getHostString();
        log.info("[Authentication] {} - {}", ip, exchange.getRequest().getPath());
        ServerHttpRequest request = exchange.getRequest();
        // 1. 判断是否拦截
        if (isExclude(request.getPath().toString())) {
            log.info("[Authentication] {} - 不拦截", request.getURI());
            return chain.filter(exchange);
        }
        // 2. 获取 TOKEN
        String token = null;
        List<String> headers = request.getHeaders().get("authorization"); // token
        if (headers != null && !headers.isEmpty()) {
            token = headers.get(0);
        }
        // 3. 校验 TOKEN
        Long userId;
        try {
            userId = jwtTool.parseToken(token);
        } catch (UnauthorizedException e) {
            log.info("[Authentication] {} - 校验失败", request.getURI());
            ServerHttpResponse response = exchange.getResponse();
            response.setStatusCode(HttpStatus.UNAUTHORIZED);
            return response.setComplete();
        }
        log.info("[Authentication] {} - 校验成功 (UserId: {})", request.getURI(), userId);
        // 4. 通过 header 传递用户 ID
        String userInfo = userId.toString();
        ServerWebExchange newExchange = exchange.mutate()
                .request(builder -> builder.header("user-info", userInfo))
                .build();
        System.out.println(newExchange.getRequest().getHeaders());
        // 5. 放行
        return chain.filter(newExchange);
    }

    private boolean isExclude(String path) {
        for(String pathPattern : authProperties.getExcludePaths()) {
            if(antPathMatcher.match(pathPattern, path)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public int getOrder() { // Filter优先级
        return 0;
    }  // Filter 优先级
}
