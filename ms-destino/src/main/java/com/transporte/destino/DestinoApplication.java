package com.transporte.destino;

import com.transporte.destino.config.JwtProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@EnableDiscoveryClient
@SpringBootApplication
@EnableConfigurationProperties(JwtProperties.class)
public class DestinoApplication {

    public static void main(String[] args) {

        SpringApplication.run(DestinoApplication.class, args);
    }
}
