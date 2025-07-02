package ru.itone.warehouse.product.service;

import ru.itone.warehouse.exception.WarehouseCapacityExceedException;
import ru.itone.warehouse.product.dto.ProductRequest;
import ru.itone.warehouse.product.dto.ProductDto;
import ru.itone.warehouse.product.entity.Product;
import ru.itone.warehouse.product.mapper.ProductMapper;
import ru.itone.warehouse.product.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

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

        // Подсчет общего количества товаров на складе
        int currentTotal = productRepository.findAll().stream()
                .mapToInt(Product::getCount)
                .sum();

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