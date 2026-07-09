package com.zincoid.main.controller;

import com.zincoid.main.service.TestService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/main/test")
@RestController
@Slf4j
@RequiredArgsConstructor
public class TestController {

    private final TestService testService;

    @GetMapping("/version")
    public String version() {
        return testService.version();
    }

    @GetMapping("/_version")
    public String _version() {
        return testService._version();
    }
}
