package com.zincoid.gateway.filter;

import lombok.Data;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.OrderedGatewayFilter;
import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.util.AntPathMatcher;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.util.List;

@Component
public class AuthGatewayFilterFactory extends AbstractGatewayFilterFactory<AuthGatewayFilterFactory.Config> {  // Filter 方式2 GatewayFilter (项目暂时不用)

    private final AntPathMatcher antPathMatcher = new AntPathMatcher();

    public AuthGatewayFilterFactory() {
        super(Config.class);
    }

    @Override
    public GatewayFilter apply(Config config) {
        return new OrderedGatewayFilter(new GatewayFilter() {
            @Override
            public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
                System.out.println("[AuthenticationGatewayFilter] PRE Priority: " + config.getPriority());
                ServerHttpRequest request = exchange.getRequest();
                if(antPathMatcher.match("/user/login", request.getPath().toString())) {
                    System.out.println(request.getURI() + " : 登录.");
                    return chain.filter(exchange).then(Mono.fromRunnable(() ->
                            System.out.println("[AuthenticationGatewayFilter] POST Priority: " + config.getPriority())));
                }
                return chain.filter(exchange);
            }
        }, config.getPriority());
    }

    // 读取 yaml 配置参数
    @Data
    public static class Config {
        private int priority;
    }

    @Override
    public List<String> shortcutFieldOrder() {
        return List.of("priority");
    }
}
