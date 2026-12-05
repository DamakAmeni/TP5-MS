package com.exemple.historique;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import com.exemple.historique.config.HistoriqueParams;

@SpringBootApplication
@EnableFeignClients

@EnableConfigurationProperties(HistoriqueParams.class)

public class HistoriqueServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(HistoriqueServiceApplication.class, args);
    }
}