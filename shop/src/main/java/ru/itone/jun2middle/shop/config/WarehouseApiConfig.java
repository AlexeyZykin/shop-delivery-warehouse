package ru.itone.jun2middle.shop.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = "warehouse.api")
@Data
public class WarehouseApiConfig {

    private String baseUrl;

    private String reserveOrderPath;

    private String getProductsPath;

    public String getReserveOrderUri() {
        return baseUrl + reserveOrderPath;
    }

    public String getFetchProductsUri() {
        return baseUrl + getProductsPath;
    }

}
