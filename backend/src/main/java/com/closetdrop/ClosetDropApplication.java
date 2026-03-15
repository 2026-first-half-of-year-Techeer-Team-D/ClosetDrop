package com.closetdrop;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class ClosetDropApplication {

    public static void main(String[] args) {
        SpringApplication.run(ClosetDropApplication.class, args);
    }
}
