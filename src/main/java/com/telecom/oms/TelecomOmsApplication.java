package com.telecom.oms;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class TelecomOmsApplication {

    public static void main(String[] args) {
        SpringApplication.run(TelecomOmsApplication.class, args);
    }
}
