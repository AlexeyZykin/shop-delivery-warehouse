package ru.itone.jun2middle.shop.model.dto;


import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Value;

/**
 * Входные данные запроса для создания/обновления пользователя
 */
@Valid
@Value
public class CreateUserRequest {


    @NotBlank
    String fio;

    @NotBlank
    @Email
    String email;

    @NotNull
    @JsonProperty("location_x")
    Integer locationX;

    @NotNull
    @JsonProperty("location_y")
    Integer locationY;


}
