package com.emall.userservice.service.impl;

import com.emall.userservice.config.HotProperties;
import com.emall.userservice.service.TestService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TestServiceImpl implements TestService
{
    private final HotProperties hotProperties;

    @Override
    public String getVersion() {
        return hotProperties.getVersion();
    }
}
