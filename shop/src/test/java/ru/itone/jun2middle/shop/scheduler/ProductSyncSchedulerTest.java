package ru.itone.jun2middle.shop.scheduler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mapstruct.factory.Mappers;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.web.client.RestClient;
import ru.itone.jun2middle.shop.config.WarehouseApiConfig;
import ru.itone.jun2middle.shop.mapper.ProductMapper;
import ru.itone.jun2middle.shop.model.dto.ProductDto;
import ru.itone.jun2middle.shop.model.entity.Product;
import ru.itone.jun2middle.shop.repository.ProductRepository;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;
import java.util.stream.StreamSupport;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProductSyncSchedulerTest {

    @Mock
    ProductRepository productRepository;
    @Spy
    ProductMapper productMapper = Mappers.getMapper(ProductMapper.class);
    @Mock
    WarehouseApiConfig warehouseApiConfig;
    @Mock
    RestClient restClient;
    @Mock
    RestClient.RequestHeadersUriSpec requestHeadersUriSpec;
    @Mock
    RestClient.ResponseSpec responseSpec;

    @InjectMocks
    ProductSyncScheduler productSyncScheduler;

    @Test
    void updateShopInventory_saveNonExistsProduct() {
        var existingProduct = new Product(UUID.randomUUID(), "Телефон", 1, BigDecimal.ONE);
        var newProductFromWarehouse = new Product(UUID.randomUUID(), "Ноутбук", 1, BigDecimal.ONE);

        var existingProductDto = ProductDto.builder()
                .id(existingProduct.getId())
                .name(existingProduct.getName())
                .size(existingProduct.getSize())
                .build();
        var newProductFromWarehouseDto = ProductDto.builder()
                .id(newProductFromWarehouse.getId())
                .name(newProductFromWarehouse.getName())
                .size(newProductFromWarehouse.getSize())
                .build();

        var productsFromWarehouse = List.of(
                existingProductDto,
                newProductFromWarehouseDto
        );

        when(restClient.get()).thenReturn(requestHeadersUriSpec);
        when(requestHeadersUriSpec.uri(anyString())).thenReturn(requestHeadersUriSpec);
        when(requestHeadersUriSpec.retrieve()).thenReturn(responseSpec);
        when(responseSpec.onStatus(any(), any())).thenReturn(responseSpec);
        when(responseSpec.body(any(ParameterizedTypeReference.class))).thenReturn(productsFromWarehouse);

        when(productRepository.findAll()).thenReturn(List.of(existingProduct));
        when(productRepository.saveAll(anyList())).thenAnswer(inv -> inv.getArgument(0));
        when(warehouseApiConfig.getFetchProductsUri()).thenReturn("uri");

        productSyncScheduler.updateShopInventory();

        verify(productRepository).saveAll(argThat(it -> {
                    var productsToSave = StreamSupport.stream(it.spliterator(), false)
                            .toList();

                    var isValidSize = productsToSave.size() == 1;

                    var productToSave = productsToSave.get(0);
                    var isNewProduct = productToSave.getId().equals(newProductFromWarehouse.getId());

                    return isValidSize && isNewProduct;
                }
        ));
    }


}