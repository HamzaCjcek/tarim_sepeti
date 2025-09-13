package com.project.tarim_sepeti;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients(basePackages = "com.project.tarim_sepeti.api")
public class TarimSepetiApplication {
    public static void main(String[] args) {
        SpringApplication.run(TarimSepetiApplication.class, args);
    }
}
