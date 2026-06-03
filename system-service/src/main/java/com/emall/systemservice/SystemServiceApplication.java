package com.emall.systemservice;

import com.emall.api.config.DefaultFeignConfig;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableFeignClients(basePackages = "com.emall.api.client", defaultConfiguration = DefaultFeignConfig.class)
@EnableDiscoveryClient
@SpringBootApplication
public class SystemServiceApplication
{
    public static void main(String[] args) {
        SpringApplication.run(SystemServiceApplication.class, args);
    }
}
