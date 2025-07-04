package ru.itone.warehouse.service.impl;

import ru.itone.warehouse.exception.WarehouseCapacityExceedException;
import ru.itone.warehouse.model.dto.ProductRequest;
import ru.itone.warehouse.model.dto.ProductDto;
import ru.itone.warehouse.model.entity.Product;
import ru.itone.warehouse.mapper.ProductMapper;
import ru.itone.warehouse.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import ru.itone.warehouse.service.ProductService;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProductServiceImpl implements ProductService {
    private static final int WAREHOUSE_CAPACITY = 100;
    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    /**
     * Добавляет новый товар или увеличивает количество существующего товара
     *
     * @param productRequest данные товара
     * @return обновленный товар
     * @throws WarehouseCapacityExceedException если будет превышена вместимость склада
     */
    @Override
    public ProductDto addOrUpdateProduct(ProductRequest productRequest) {
        Optional<Product> optionalProduct = productRepository.findProductByName(productRequest.getName());

        // Получаем сумму товаров со склада и 0 если пусто
        int currentTotal = Optional.ofNullable(productRepository.getTotalProductCount()).orElse(0);

        int additionalCount = productRequest.getCount();

        // Если товар существует, отнимаем его текущее количество
        // чтобы не считать повторно при добавлении нового количества
        if (optionalProduct.isPresent()) {
            currentTotal -= optionalProduct.get().getCount();
        }

        checkWarehouseCapacity(currentTotal + additionalCount);

        Product product = optionalProduct
                .map(existingProduct -> {
                    existingProduct.setCount(existingProduct.getCount() + additionalCount);
                    log.info("Product with name {} updated and count increased to {}", productRequest.getName(), existingProduct.getCount());
                    return existingProduct;
                })
                .orElseGet(() -> {
                    Product newProduct = productMapper.toEntity(productRequest);
                    log.info("Product with name {} was added", productRequest.getName());
                    return newProduct;
                });

        return productMapper.toResponse(productRepository.save(product));
    }

    /**
     * Возвращает список всех товаров которые есть складе
     *
     * @return список всех товаров
     */
    @Override
    public List<ProductDto> getAllProducts() {
        return productRepository.findAll().stream()
                .map(productMapper::toResponse)
                .toList();
    }

    /**
     * Проверяет не превышена ли вместимость склада < 100
     *
     * @param totalCapacity общее количество товаров
     * @throws WarehouseCapacityExceedException
     */
    private void checkWarehouseCapacity(int totalCapacity) {
        if (totalCapacity > WAREHOUSE_CAPACITY) {
            throw new WarehouseCapacityExceedException("Warehouse cannot store more than " + WAREHOUSE_CAPACITY);
        }
    }
}