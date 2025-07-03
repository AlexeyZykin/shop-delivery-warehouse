package ru.itone.warehouse.product;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.itone.warehouse.exception.WarehouseCapacityExceedException;
import ru.itone.warehouse.product.dto.ProductDto;
import ru.itone.warehouse.product.dto.ProductRequest;
import ru.itone.warehouse.product.entity.Product;
import ru.itone.warehouse.product.mapper.ProductMapper;
import ru.itone.warehouse.product.repository.ProductRepository;
import ru.itone.warehouse.product.service.ProductServiceImpl;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.never;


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

    @Test
    void addOrUpdateProduct_throwException_whenExceedCapacity() {
        Product existingProduct = new Product();
        existingProduct.setName("Bread");
        existingProduct.setCount(96);

        when(productRepository.getTotalProductCount()).thenReturn(96);

        ProductRequest productRequest = ProductRequest.builder()
                .name("Milk")
                .count(10)
                .build();

        assertThrows(WarehouseCapacityExceedException.class, () -> {
            productService.addOrUpdateProduct(productRequest);
        });

        verify(productRepository).getTotalProductCount();
        verify(productRepository, never()).save(any());
    }

    @Test
    void getAllProducts_returnsAllProducts() {
        Product product1 = new Product();
        product1.setName("Milk");
        product1.setCount(12);

        Product product2 = new Product();
        product2.setName("Bread");
        product2.setCount(36);

        List<Product> products = List.of(product1, product2);

        ProductDto productDto1 = ProductDto.builder()
                .name("Milk")
                .count(12)
                .build();

        ProductDto productDto2 = ProductDto.builder()
                .name("Bread")
                .count(36)
                .build();

        when(productRepository.findAll()).thenReturn(products);
        when(productMapper.toResponse(product1)).thenReturn(productDto1);
        when(productMapper.toResponse(product2)).thenReturn(productDto2);

        List<ProductDto> result = productService.getAllProducts();

        assertEquals(2, result.size());
        assertEquals("Milk", result.get(0).getName());
        assertEquals("Bread", result.get(1).getName());
        verify(productRepository).findAll();
        verify(productMapper).toResponse(product1);
        verify(productMapper).toResponse(product2);
    }
}