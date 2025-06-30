package ru.itone.jun2middle.shop.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ru.itone.jun2middle.shop.mapper.UserMapper;
import ru.itone.jun2middle.shop.model.dto.UserDto;
import ru.itone.jun2middle.shop.service.UserService;

@AllArgsConstructor
@RestController
@RequestMapping("/api/shop/v1/user")
@Validated
public class UserController {

    private final UserService userService;
    private final UserMapper userMapper;

    /**
     * Создает нового пользователя или обновляет существующего (если пользователь
     * с таким ФИО уже существует)
     *
     * @param fio Фио пользователя
     * @param email Email пользователя
     * @param locationX Координата X местоположения пользователя
     * @param locationY Координат Y местоположения пользователя
     * @return {@link UserDto}, HTTP-status 201 CREATED
     * @throws MethodArgumentNotValidException
     * */
    @PostMapping()
    public ResponseEntity<?> createUser(
            @RequestParam @NotBlank String fio,
            @RequestParam @NotBlank @Email String email,
            @RequestParam("location_x") @NotNull Integer locationX,
            @RequestParam("location_y") @NotNull Integer locationY
    ) {
        var user = userMapper.toDto(
                userService.createUser(
                        fio,
                        email,
                        locationX,
                        locationY
                )
        );
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(user);
    }
}
