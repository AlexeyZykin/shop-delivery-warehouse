package ru.itone.jun2middle.shop.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import ru.itone.jun2middle.shop.mapper.OrderMapper;
import ru.itone.jun2middle.shop.model.dto.OrderDto;
import ru.itone.jun2middle.shop.model.dto.OrderStatusDto;
import ru.itone.jun2middle.shop.model.entity.Order;
import ru.itone.jun2middle.shop.model.entity.OrderStatus;
import ru.itone.jun2middle.shop.service.OrderService;
import ru.itone.jun2middle.shop.service.OrderStatusHandler;

import java.util.UUID;

import static org.hamcrest.Matchers.notNullValue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(controllers = OrderController.class)
public class OrderControllerTest {

    @Autowired
    MockMvc mvc;

    @MockBean
    OrderService orderService;

    @MockBean
    OrderStatusHandler orderStatusHandler;

    @MockBean
    OrderMapper orderMapper;

    @Test
    void createOrder_validRequest() throws Exception {
        var orderDto = OrderDto.builder()
                .id(UUID.fromString("c1a7025a-3f61-4542-a9a5-2968d406ccab"))
                .productId(UUID.fromString("999aa405-d7eb-4a6e-88a5-272eaeefdd18"))
                .userId(UUID.fromString("14a88c98-d710-49ca-99c2-6c3749311b71"))
                .build();
        when(orderService.createOrder(any(UUID.class), any(UUID.class))).thenReturn(new Order());
        when(orderMapper.toDto(any(Order.class))).thenReturn(orderDto);

        mvc.perform(post("/api/shop/v1/order/create-order")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "productId": "999aa405-d7eb-4a6e-88a5-272eaeefdd18",
                                    "userId": "14a88c98-d710-49ca-99c2-6c3749311b71"
                                }
                                """))
                .andExpect(status().is2xxSuccessful())
                .andExpect(jsonPath("$.id").value(orderDto.getId().toString()))
                .andExpect(jsonPath("$.productId").value(orderDto.getProductId().toString()))
                .andExpect(jsonPath("$.userId").value(orderDto.getUserId().toString()));
    }

    @Test
    void createOrder_invalidRequest() throws Exception {
        var orderDto = OrderDto.builder()
                .id(UUID.fromString("c1a7025a-3f61-4542-a9a5-2968d406ccab"))
                .productId(UUID.fromString("999aa405-d7eb-4a6e-88a5-272eaeefdd18"))
                .userId(UUID.fromString("14a88c98-d710-49ca-99c2-6c3749311b71"))
                .build();
        when(orderService.createOrder(any(), any())).thenReturn(new Order());
        when(orderMapper.toDto(any())).thenReturn(orderDto);

        mvc.perform(post("/api/shop/v1/order/create-order")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "productId": null,
                                    "userId": null
                                }
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value("BAD_REQUEST"))
                .andExpect(jsonPath("$.message").exists())
                .andExpect(jsonPath("$.message").value(notNullValue()))
                .andExpect(jsonPath("$.timestamp").exists())
                .andExpect(jsonPath("$.timestamp").value(notNullValue()));
    }


    @Test
    void changeStatus_ValidRequest() throws Exception {
        when(orderMapper.toEntityStatus(any(OrderStatusDto.class))).thenReturn(OrderStatus.ERROR);

        mvc.perform(post("/api/shop/v1/order/change-status")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "shopOrderId": "c1a7025a-3f61-4542-a9a5-2968d406ccab",
                                    "status": "error",
                                    "description": "Ошибка в сервисе службы доставки"
                                }
                                """))
                .andExpect(status().isOk());
    }

    @Test
    void changeStatus_InvalidRequest() throws Exception {
        when(orderMapper.toEntityStatus(any(OrderStatusDto.class))).thenReturn(OrderStatus.ERROR);

        mvc.perform(post("/api/shop/v1/order/change-status")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "shopOrderId": "c1a7025a-3f61-4542-a9a5-2968d406ccab",
                                    "status": "Несуществующий статус",
                                    "description": "Ошибка в сервисе службы доставки"
                                }
                                """))
                .andExpect(status().is4xxClientError());
    }


}