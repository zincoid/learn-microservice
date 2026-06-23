package com.zincoid.api.config;

import com.zincoid.common.utils.UserContext;
import feign.Logger;
import feign.RequestInterceptor;
import feign.RequestTemplate;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Slf4j
@Configuration
public class DefaultFeignConfig {

    // Feign 拦截器 - 微服务互相转发时传递信息
    @Bean
    public RequestInterceptor userInfoRequestInterceptor() {
        return new RequestInterceptor() {
            @Override
            public void apply(RequestTemplate template) {
                Long userId = UserContext.getUser();
                if (userId != null) {
                    log.info("[FeignRequestInterceptor] UserInfo Added - UserID: {}", userId);
                    template.header("user-info", userId.toString());
                } else {
                    log.info("[FeignRequestInterceptor] No UserInfo");
                }
            }
        };
    }

    // Feign 日志 - 日志等级控制
    @Bean
    public Logger.Level feignLogLevel() {
        return Logger.Level.FULL;
    }
}
