package com.swifttech.communication.config;

import org.springframework.boot.actuate.autoconfigure.tracing.otlp.OtlpAutoConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class JaegerConfig {

    @Bean
    OtlpAutoConfiguration otlpTracingAutoConfiguration() {
        return new OtlpAutoConfiguration();
    }
}
