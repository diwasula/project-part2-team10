package com.transit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Entry point for the Transit Hub Spring Boot application.
 *
 * @SpringBootApplication enables:
 *  - @Configuration       (bean definitions)
 *  - @EnableAutoConfiguration (auto-config based on classpath)
 *  - @ComponentScan       (scans com.transit and sub-packages)
 */

@SpringBootApplication
public class TransitApplication {

    public static void main(String[] args) {
        SpringApplication.run(TransitApplication.class, args);
    }
}
