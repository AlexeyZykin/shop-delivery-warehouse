package ru.itone.warehouse.product.service;

import ru.itone.warehouse.product.dto.ProductRequest;
import ru.itone.warehouse.product.dto.ProductDto;
import ru.itone.warehouse.product.entity.Product;
import ru.itone.warehouse.product.mapper.ProductMapper;
import ru.itone.warehouse.product.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    @Override
    public ProductDto addOrUpdateProduct(ProductRequest productRequest) {
        Product product = productRepository.findProductByName(productRequest.getName());
        if (product == null) {
            product = productMapper.toEntity(productRequest);
            product = productRepository.save(product);
            log.info("Product with name {} was added", productRequest.getName());
        } else {
            product.setCount(productRequest.getCount() + product.getCount());
            product = productRepository.save(product);
            log.info("Product with name {} updated and count increased to {}", productRequest.getName(), product.getCount());
        }
        return productMapper.toResponse(product);
    }
}