package com.devbuild.soutenanceservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class SoutenanceServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(SoutenanceServiceApplication.class, args);
    }

}
