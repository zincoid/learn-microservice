package com.zincoid.gateway.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.List;

@Data
@Component
@ConfigurationProperties(prefix = "lm.auth")
public class AuthProperties {  // 加载 yaml 配置的放行路径

    private List<String> excludePaths;
}
