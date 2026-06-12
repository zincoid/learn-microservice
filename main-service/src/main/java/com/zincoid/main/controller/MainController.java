package com.zincoid.main.controller;

import com.zincoid.main.service.MainService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/main")
@RestController
@Slf4j
@RequiredArgsConstructor
public class MainController {

    private final MainService mainService;

    @GetMapping("/version")
    public String version() {
        return mainService.version();
    }

    @GetMapping("/_version")
    public String _version() {
        return mainService._version();
    }

    @GetMapping("/send")
    public void send() {
        mainService.send();
    }
}
