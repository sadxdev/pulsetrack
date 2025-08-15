package com.bashverse.pulsetrack;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class PulsetrackApplication {

    public static void main(String[] args) {
        SpringApplication.run(PulsetrackApplication.class, args);
    }

}
