package com.zincoid.api.fallback;

import com.zincoid.api.client.UserClient;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.openfeign.FallbackFactory;

@Slf4j
public class UserClientFallbackFactory implements FallbackFactory<UserClient> {

    @Override
    public UserClient create(Throwable cause) {
        return new UserClient() {
            @Override
            public String version() {
                log.error("[UserClient Fallback] Failed to get version");
                // throw new RuntimeException(cause);
                return null;
            }
        };
    }
}
