package com.emall.systemservice.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(prefix = "em.hot")
public class HotProperties  // 微服务名规则的配置文件支持配置自动热更 @Value方法的配置需加@RefreshScope注解
{
    String version;
}
