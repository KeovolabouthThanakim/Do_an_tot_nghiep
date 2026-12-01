package com.zazashop.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
@EnableAsync   // gửi email chạy nền (EmailService.send)
public class ZazashopShopApplication {
    public static void main(String[] args) {
        SpringApplication.run(ZazashopShopApplication.class, args);
    }
}
