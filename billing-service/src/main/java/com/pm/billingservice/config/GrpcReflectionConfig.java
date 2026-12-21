package com.pm.billingservice.config;

import io.grpc.BindableService;
import io.grpc.protobuf.services.ProtoReflectionService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GrpcReflectionConfig {

    @Bean
    public BindableService legacyGrpcReflectionService() {
        return ProtoReflectionService.newInstance();
    }
}