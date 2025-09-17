package org.ddcn41.ticketing_system.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @GetMapping("/")
    public String home() {
        return "스프링부트 애플리케이션이 정상적으로 실행";
    }

    @GetMapping("/test")
    public String test() {
        return "테스트 페이지";
    }
}