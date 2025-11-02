package com.sistema.controldental;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.web.config.EnableSpringDataWebSupport;

@SpringBootApplication
@EnableSpringDataWebSupport
public class ControlDentalApplication {

    public static void main(String[] args) {
        SpringApplication.run(ControlDentalApplication.class, args);
    }

}
