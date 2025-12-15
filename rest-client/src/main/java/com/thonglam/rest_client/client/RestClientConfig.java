package com.thonglam.rest_client.client;


import org.springframework.context.annotation.Configuration;
import org.springframework.web.service.registry.ImportHttpServices;
@Configuration
@ImportHttpServices(basePackages = "com.thonglam.rest_client.client",
        types = {ProductClient.class}, group = "rest-client")
public class RestClientConfig {
}
