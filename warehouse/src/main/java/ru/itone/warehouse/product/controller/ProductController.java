package ru.itone.warehouse.product.controller;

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
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.http.converter.HttpMessageNotReadableException;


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
     * @throws ValidationException             если не валидны входные данные.
     * @throws HttpMessageNotReadableException если не удалось прочитать тело запроса
     * @throws MethodArgumentNotValidException если передан непаривльный тип в параметр
     * @throws RuntimeException                если произошла любая другая ошибка
     **/

    @PostMapping("/product")
    public ResponseEntity<ProductDto> addOrUpdateProduct(@Valid @RequestBody ProductRequest request) {
        return ResponseEntity.ok(productService.addOrUpdateProduct(request));
    }
}