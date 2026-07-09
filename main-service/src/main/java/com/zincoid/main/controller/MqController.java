package com.zincoid.main.controller;

import com.zincoid.main.service.MqService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/main/mq")
@RestController
@Slf4j
@RequiredArgsConstructor
public class MqController {

    private final MqService mqService;

    @GetMapping("/send")
    public void send() {
        mqService.send();
    }
}
