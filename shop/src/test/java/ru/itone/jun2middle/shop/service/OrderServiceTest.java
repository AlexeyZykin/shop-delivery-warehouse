package ru.itone.jun2middle.shop.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mapstruct.factory.Mappers;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestClient;
import ru.itone.jun2middle.shop.config.DeliveryApiConfig;
import ru.itone.jun2middle.shop.config.WarehouseApiConfig;
import ru.itone.jun2middle.shop.mapper.OrderMapper;
import ru.itone.jun2middle.shop.model.dto.ReserveOrderRequest;
import ru.itone.jun2middle.shop.model.dto.ReserveOrderResponse;
import ru.itone.jun2middle.shop.model.dto.SendOrderToDeliveryRequest;
import ru.itone.jun2middle.shop.model.entity.Order;
import ru.itone.jun2middle.shop.model.entity.Product;
import ru.itone.jun2middle.shop.model.entity.User;
import ru.itone.jun2middle.shop.repository.OrderRepository;
import ru.itone.jun2middle.shop.repository.ProductRepository;
import ru.itone.jun2middle.shop.repository.UserRepository;

import java.util.Optional;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class OrderServiceTest {

    @Mock
    OrderRepository orderRepository;
    @Mock
    ProductRepository productRepository;
    @Mock
    UserRepository userRepository;
    @Mock
    OrderStatusService orderStatusService;
    @Mock
    WarehouseApiConfig warehouseApiConfig;
    @Mock
    DeliveryApiConfig deliveryApiConfig;
    @Spy
    OrderMapper orderMapper = Mappers.getMapper(OrderMapper.class);;
    @Mock
    RestClient restClient;
    @Mock
    private RestClient.RequestBodyUriSpec requestBodyUriSpec;
    @Mock
    private RestClient.RequestBodySpec requestBodySpec;
    @Mock
    private RestClient.ResponseSpec responseSpec;

    @InjectMocks
    OrderService orderService;

    @Test
    void createOrder_ValidateExternalAPICalls() {
        var product = Product.builder()
                .id(UUID.fromString("c1a7025a-3f61-4542-a9a5-2968d406ccab"))
                .name("Стул")
                .size(2)
                .build();
        var user = User.builder()
                .id(UUID.fromString("14a88c98-d710-49ca-99c2-6c3749311b71"))
                .fio("Кононова Юлия Александровна")
                .email("test1@gmail.com")
                .locationX(123)
                .locationY(123)
                .build();
        var order = Order.builder()
                .id(UUID.fromString("14a88c98-d710-49ca-99c2-6c3749311b71"))
                .productId(product.getId())
                .userId(user.getId())
                .build();

        when(productRepository.findById(any())).thenReturn(Optional.of(product));
        when(userRepository.findById(any())).thenReturn(Optional.of(user));
        when(orderRepository.save(any())).thenReturn(order);
        when(warehouseApiConfig.getReserveOrderUri()).thenReturn("uri");
        when(deliveryApiConfig.getSendOrderUri()).thenReturn("uri");

        when(restClient.post()).thenReturn(requestBodyUriSpec);
        when(requestBodyUriSpec.uri(anyString())).thenReturn(requestBodySpec);
        when(requestBodySpec.contentType(MediaType.APPLICATION_JSON)).thenReturn(requestBodySpec);
        when(requestBodySpec.body(any(ReserveOrderRequest.class))).thenReturn(requestBodySpec);
        when(requestBodySpec.body(any(SendOrderToDeliveryRequest.class))).thenReturn(requestBodySpec);
        when(requestBodySpec.retrieve()).thenReturn(responseSpec);
        when(responseSpec.onStatus(any(),any())).thenReturn(responseSpec);
        when(responseSpec.body(ReserveOrderResponse.class))
                .thenReturn(ReserveOrderResponse.builder().shopOrderId(order.getId()).build());
        when(responseSpec.toBodilessEntity()).thenReturn(ResponseEntity.ok().build());

        orderService.createOrder(product.getId(), user.getId());

        verify(orderMapper).toSendOrderToDeliveryRequest(any(Order.class), any(Product.class), any(User.class));
        verify(productRepository).findById(product.getId());
        verify(userRepository).findById(user.getId());
        verify(orderRepository).save(any());
        verify(restClient, times(2)).post();
    }

}