package com.transporte.gateway;

import com.transporte.gateway.config.GatewaySecurityProperties;
import com.transporte.gateway.config.JwtProperties;
import com.transporte.gateway.config.RateLimitProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@EnableDiscoveryClient
@SpringBootApplication
@EnableConfigurationProperties({JwtProperties.class, RateLimitProperties.class, GatewaySecurityProperties.class})
public class GatewayApplication {

    public static void main(String[] args) {

        SpringApplication.run(GatewayApplication.class, args);
    }
}
