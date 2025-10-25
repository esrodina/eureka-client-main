package com.example.eureka_client.eureka_client.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@org.springframework.stereotype.Controller
@RequestMapping("/api/eureka-client-main/")
@RestController
@Slf4j
public class Controller {


    @Value("${spring.eureka-client.name}")
    private String appName;

    @Autowired
    private RestTemplate restTemplate;

    @GetMapping("/test-eureka")
    public @ResponseBody
    String greeting() {
        String response = restTemplate.getForObject(appName + "/api/eureka-client/greeting", String.class);
        log.info("RESPONSE {}", response);
        return response;
    }
}
