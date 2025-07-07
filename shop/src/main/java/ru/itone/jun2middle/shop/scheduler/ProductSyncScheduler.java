package ru.itone.jun2middle.shop.scheduler;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.coyote.BadRequestException;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpStatusCode;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClient;
import ru.itone.jun2middle.shop.config.WarehouseApiConfig;
import ru.itone.jun2middle.shop.mapper.ProductMapper;
import ru.itone.jun2middle.shop.model.dto.ExceptionResponse;
import ru.itone.jun2middle.shop.model.dto.ProductDto;
import ru.itone.jun2middle.shop.model.entity.Product;
import ru.itone.jun2middle.shop.repository.ProductRepository;

import java.util.List;

@Slf4j
@AllArgsConstructor
@Service
public class ProductSyncScheduler {

    private static final int SCHEDULER_TIMEOUT_MS = 10_000;

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;
    private final RestClient restClient;
    private final WarehouseApiConfig warehouseApiConfig;

    /**
     * Запрос продуктов со склада и запись их в БД магазина по расписанию
     */
    @Scheduled(fixedRate = SCHEDULER_TIMEOUT_MS)
    public void updateShopInventory() {
        try {
            var productsFromWarehouse = fetchProductsFromWarehouse();

            var productIdsFromShop = productRepository.findAll()
                    .stream()
                    .map(Product::getId)
                    .toList();

            var newProducts = productsFromWarehouse
                    .stream()
                    .filter(p -> !productIdsFromShop.contains(p.getId()))
                    .toList();

            productRepository.saveAll(newProducts);
        } catch (ResourceAccessException e) {
            log.error("Warehouse service unavailable: {}", e.getMessage());
        }
    }

    /**
     * Запрос продуктов со склада
     */
    private List<Product> fetchProductsFromWarehouse() {
        List<ProductDto> products = restClient.get()
                .uri(warehouseApiConfig.getFetchProductsUri())
                .retrieve()
                .onStatus(HttpStatusCode::is4xxClientError, ((request, response) -> {
                    final var exResponse = new ObjectMapper().readValue(response.getBody(), ExceptionResponse.class);
                    throw new BadRequestException(exResponse.getMessage());
                }))
                .body(new ParameterizedTypeReference<>() {
                });
        return products.stream()
                .map(productMapper::toEntity)
                .toList();
    }

}
