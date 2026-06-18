package com.zincoid.main.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(prefix = "lm.hot")
public class HotProperties {

    // 微服务特定命名规则配置文件支持自动热更
    // @Value配置属性需加@RefreshScope注解
    String version;
}
