package ru.itone.warehouse.product;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.itone.warehouse.product.dto.ProductDto;
import ru.itone.warehouse.product.dto.ProductRequest;
import ru.itone.warehouse.product.entity.Product;
import ru.itone.warehouse.product.mapper.ProductMapper;
import ru.itone.warehouse.product.repository.ProductRepository;
import ru.itone.warehouse.product.service.ProductServiceImpl;

import java.util.Optional;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
public class ProductServiceImplTest {
    @Mock
    private ProductRepository productRepository;

    @Mock
    private ProductMapper productMapper;

    @InjectMocks
    private ProductServiceImpl productService;

    @Test
    void addOrUpdateProduct_addNewProduct_whenNotExists() {
        ProductRequest productRequest = ProductRequest.builder()
                .name("Sweets")
                .count(12)
                .build();

        when(productRepository.findProductByName("Sweets")).thenReturn(Optional.empty());

        Product product = new Product();
        product.setName("Sweets");
        product.setCount(12);

        when(productMapper.toEntity(productRequest)).thenReturn(product);
        when(productRepository.save(product)).thenReturn(product);

        ProductDto productDto = ProductDto.builder()
                .name("Sweets")
                .count(12)
                .build();

        when(productMapper.toResponse(product)).thenReturn(productDto);

        ProductDto result = productService.addOrUpdateProduct(productRequest);

        assertEquals("Sweets", result.getName());
        assertEquals(12, result.getCount());
        verify(productRepository).findProductByName("Sweets");
        verify(productRepository).save(product);
        verify(productMapper).toEntity(productRequest);
        verify(productMapper).toResponse(product);
    }

    @Test
    void addOrUpdateProduct_updateProduct_whenExists() {
        ProductRequest productRequest = ProductRequest.builder()
                .name("Bread")
                .count(23)
                .build();

        Product product = new Product();
        product.setName("Bread");
        product.setCount(13);

        when(productRepository.findProductByName("Bread")).thenReturn(Optional.of(product));

        Product updatedProduct = new Product();
        updatedProduct.setName("Bread");
        updatedProduct.setCount(36);

        when(productRepository.save(product)).thenReturn(updatedProduct);

        ProductDto productDto = ProductDto.builder()
                .name("Bread")
                .count(36)
                .build();

        when(productMapper.toResponse(updatedProduct)).thenReturn(productDto);

        ProductDto result = productService.addOrUpdateProduct(productRequest);

        assertEquals("Bread", result.getName());
        assertEquals(36, result.getCount());
        verify(productRepository).findProductByName("Bread");
        verify(productRepository).save(product);
        verify(productMapper).toResponse(updatedProduct);
    }
}