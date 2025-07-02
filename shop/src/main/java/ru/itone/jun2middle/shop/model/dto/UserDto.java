package ru.itone.jun2middle.shop.model.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Value;

import java.util.UUID;

/**
 * Dto пользователя с ID, ФИО, email и координатами местоположения для доставки
 * */
@Value
@Builder
public class UserDto {

        UUID id;

        String fio;

        String email;

        @JsonProperty("location_x") Integer locationX;

        @JsonProperty("location_y") Integer locationY;

}
