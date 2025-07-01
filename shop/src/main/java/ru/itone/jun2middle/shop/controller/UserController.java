package ru.itone.jun2middle.shop.controller;

import jakarta.validation.ConstraintViolationException;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.itone.jun2middle.shop.mapper.UserMapper;
import ru.itone.jun2middle.shop.model.dto.CreateUserRequest;
import ru.itone.jun2middle.shop.model.dto.UserDto;
import ru.itone.jun2middle.shop.service.UserService;

@Slf4j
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
     * @param createUserRequest {@link CreateUserRequest}  Входные данные для создания/обновления пользователя
     * @return {@link UserDto}, HTTP-status 201 CREATED
     * @throws ConstraintViolationException Не проходит валидация входных данных
     * */
    @PostMapping("/create-user")
    public ResponseEntity<UserDto> createUser(
            @Validated @RequestBody CreateUserRequest createUserRequest
    ) {
        log.info("Received endpoint create-user with request: {}", createUserRequest);
        var user = userMapper.toDto(
                userService.createUser(
                        createUserRequest.getFio(),
                        createUserRequest.getEmail(),
                        createUserRequest.getLocationX(),
                        createUserRequest.getLocationY()
                )
        );
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(user);
    }
}
