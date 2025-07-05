package ru.itone.jun2middle.shop.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = "delivery.api")
@Data
public class DeliveryApiConfig {

    private String baseUrl;
    private String sendOrderPath;

    public String getSendOrderUri() {
        return baseUrl + sendOrderPath;
    }
}
