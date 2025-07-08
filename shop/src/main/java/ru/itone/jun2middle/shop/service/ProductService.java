package ru.itone.jun2middle.shop.service;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import ru.itone.jun2middle.shop.model.entity.Product;
import ru.itone.jun2middle.shop.repository.ProductRepository;

@AllArgsConstructor
@Service
public class ProductService {

    private final ProductRepository productRepository;

    public Product addProductIfNotExists(Product product) {
        return productRepository.findById(product.getId())
                .orElseGet(() -> productRepository.save(product));
    }


}
