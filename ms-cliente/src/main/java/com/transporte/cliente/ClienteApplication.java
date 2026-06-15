package com.transporte.cliente;

import com.transporte.cliente.config.JwtProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@EnableDiscoveryClient
@SpringBootApplication
@EnableConfigurationProperties(JwtProperties.class)
public class ClienteApplication {

    public static void main(String[] args) {

        SpringApplication.run(ClienteApplication.class, args);
    }
}
