package com.emall.systemservice.controller;

import com.emall.systemservice.service.TestService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/system")
@RestController
@Slf4j
@RequiredArgsConstructor
public class TestController
{
    private final TestService testService;

    @GetMapping("/version")
    public String version() {
        return testService.getVersion();
    }

    @GetMapping("/userVersion")
    public String userVersion() {
        return testService.getUserVersion();
    }

    @GetMapping("/send")
    public void send() {
        testService.send();
    }
}
