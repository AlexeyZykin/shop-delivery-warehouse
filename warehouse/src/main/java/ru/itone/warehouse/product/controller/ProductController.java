package ru.itone.warehouse.product.controller;

import org.springframework.web.bind.annotation.GetMapping;
import ru.itone.warehouse.product.dto.ProductDto;
import ru.itone.warehouse.product.dto.ProductRequest;
import ru.itone.warehouse.product.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import jakarta.validation.ValidationException;
import org.springframework.http.converter.HttpMessageNotReadableException;
import ru.itone.warehouse.exception.WarehouseCapacityExceedException;

import java.util.List;


@RestController
@RequestMapping("api/warehouse/v1")
@RequiredArgsConstructor
@Slf4j
public class ProductController {
    private final ProductService productService;

    /**
     * Увеличить количество существующего товара или добавить новый
     *
     * @param request name, size, count.
     * @return обновленный товар.
     * @throws ValidationException              если не валидны входные данные.
     * @throws HttpMessageNotReadableException  если не удалось прочитать тело запроса
     * @throws RuntimeException                 если произошла любая другая ошибка
     * @throws WarehouseCapacityExceedException если будет превышена вместимость склада
     **/
    @PostMapping("/product")
    public ResponseEntity<ProductDto> addOrUpdateProduct(@Valid @RequestBody ProductRequest request) {
        return ResponseEntity.ok(productService.addOrUpdateProduct(request));
    }

    /**
     * Получение списка всех товаров которые есть на складе
     *
     * @return список всех товаров
     */
    @GetMapping("/products")
    public ResponseEntity<List<ProductDto>> getAllProducts() {
        return ResponseEntity.ok(productService.getAllProducts());
    }
}