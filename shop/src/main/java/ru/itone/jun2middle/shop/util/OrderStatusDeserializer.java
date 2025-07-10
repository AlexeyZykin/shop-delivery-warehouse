package ru.itone.jun2middle.shop.util;

import com.fasterxml.jackson.core.JacksonException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import ru.itone.jun2middle.shop.model.dto.OrderStatusDto;

import java.io.IOException;

public class OrderStatusDeserializer extends JsonDeserializer<OrderStatusDto> {

    @Override
    public OrderStatusDto deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException, JacksonException {
        try {
            return OrderStatusDto.valueOf(jsonParser.getText().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid OrderStatus");
        }
    }
}