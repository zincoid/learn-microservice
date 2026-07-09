package com.zincoid.main.service.impl;

import com.zincoid.api.client.UserClient;
import com.zincoid.main.config.HotProperties;
import com.zincoid.main.service.TestService;
import io.seata.spring.annotation.GlobalTransactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TestServiceImpl implements TestService {

    private final HotProperties hotProperties;
    private final UserClient userClient;

    @Override
    public String version() {
        return hotProperties.getVersion();
    }

    @Override
    @GlobalTransactional  // Seata 分布式事务管理
    public String _version() {
        return userClient.version();
    }
}
