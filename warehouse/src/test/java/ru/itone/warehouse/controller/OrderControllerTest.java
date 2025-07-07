package ru.itone.warehouse.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import ru.itone.warehouse.exception.UnknownOrderException;
import ru.itone.warehouse.model.dto.OrderDto;
import ru.itone.warehouse.model.dto.OrderToDeliverRequest;
import ru.itone.warehouse.model.dto.ReserveOrderRequest;
import ru.itone.warehouse.service.OrderService;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.doNothing;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(OrderController.class)
public class OrderControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private OrderService orderService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void reserveOrder_success() throws Exception {
        UUID shorOrderId = UUID.randomUUID();
        UUID productId = UUID.randomUUID();

        ReserveOrderRequest reserveOrderRequest = ReserveOrderRequest.builder()
                .shopOrderId(shorOrderId)
                .productId(productId)
                .build();

        OrderDto response = OrderDto.builder()
                .id(UUID.randomUUID())
                .shopOrderId(shorOrderId)
                .productId(productId)
                .build();

        when(orderService.reserveOrder(any(ReserveOrderRequest.class))).thenReturn(response);

        mockMvc.perform(post("/api/warehouse/v1/order/reserve-order")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(reserveOrderRequest)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.shopOrderId").value(shorOrderId.toString()))
                .andExpect(jsonPath("$.productId").value(productId.toString()));
    }

    @Test
    void orderToDeliver_success() throws Exception {
        UUID shorOrderId = UUID.randomUUID();

        OrderToDeliverRequest request = OrderToDeliverRequest.builder()
                .shopOrderId(shorOrderId)
                .build();
        doNothing().when(orderService).orderToDeliver(request);

        mockMvc.perform(post("/api/warehouse/v1/order/order-to-deliver")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk());
    }

    @Test
    void orderToDeliver_orderNotFound() throws Exception {
        UUID shorOrderId = UUID.randomUUID();

        OrderToDeliverRequest request = OrderToDeliverRequest.builder()
                .shopOrderId(shorOrderId)
                .build();

        doThrow(new UnknownOrderException("Unknown order"))
                .when(orderService).orderToDeliver(request);

        mockMvc.perform(post("/api/warehouse/v1/order/order-to-deliver")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isNotFound());
    }
}