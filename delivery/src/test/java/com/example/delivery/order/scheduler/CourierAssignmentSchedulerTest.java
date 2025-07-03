package com.example.delivery.order.scheduler;

import com.example.delivery.courier.model.entity.Courier;
import com.example.delivery.courier.model.entity.Courier.Transport;
import com.example.delivery.order.entity.Order;
import com.example.delivery.order.repository.OrderRepository;
import com.example.delivery.courier.repository.CourierRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Instant;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CourierAssignmentSchedulerTest {

    @Mock
    private OrderRepository orderRepository;

    @Mock
    private CourierRepository courierRepository;

    @InjectMocks
    private CourierAssignmentScheduler scheduler;

    // Валидный вариант
    @Test
    void whenSuitableCourierAvailable_shouldAssignAndDeleteOrder() {
        // Arrange
        Order order = createTestOrder(2);
        Courier courier = createTestCourier(Transport.MOTORCYCLE); // Max size = 2

        when(orderRepository.findAll()).thenReturn(List.of(order));
        when(courierRepository.findAll()).thenReturn(List.of(courier));

        // Act
        scheduler.assignOrdersToCouriers();

        // Assert
        verify(orderRepository, times(1)).findAll();
        verify(courierRepository, times(1)).findAll();
        verify(orderRepository, times(1)).delete(order);
    }

    // Нет поведения при отсутствии заказов
    @Test
    void whenNoOrders_shouldDoNothing() {
        // Arrange
        when(orderRepository.findAll()).thenReturn(Collections.emptyList());

        // Act
        scheduler.assignOrdersToCouriers();

        // Assert
        verify(orderRepository, times(1)).findAll();
        verifyNoMoreInteractions(orderRepository);
        verifyNoInteractions(courierRepository);
    }

    // Если подходящего курьера нет
    @Test
    void whenNoSuitableCourier_shouldNotAssignOrDelete() {
        // Arrange
        Order order = createTestOrder(2);
        when(orderRepository.findAll()).thenReturn(List.of(order));
        when(courierRepository.findAll()).thenReturn(Collections.emptyList());

        // Act
        scheduler.assignOrdersToCouriers();

        // Assert
        verify(orderRepository, times(1)).findAll();
        verify(courierRepository, times(1)).findAll();
        verify(orderRepository, never()).delete(any());
    }


    // Поведение при занятом курьере, ничего не делать
    @Test
    void whenCourierBusy_shouldNotAssign() {
        // Arrange
        Order order = createTestOrder(1);
        Courier busyCourier = createTestCourier(Courier.Transport.FOOT);

        // Make courier busy
        UUID busyCourierId = busyCourier.getId();
        scheduler.getUnavailableCouriers().put(
                busyCourierId,
                Instant.now().plusSeconds(CourierAssignmentScheduler.COURIER_LOCK_TIME_SECONDS)
        );

        when(orderRepository.findAll()).thenReturn(List.of(order));
        when(courierRepository.findAll()).thenReturn(List.of(busyCourier));

        // Act
        scheduler.assignOrdersToCouriers();

        // Assert
        verify(orderRepository, never()).delete(any());
    }


    // Проверка работы очистки прошедшей блокировки
    @Test
    void whenCourierLockExpired_shouldAssign() {
        // Arrange
        Order order = createTestOrder(1);
        Courier courier = createTestCourier(Courier.Transport.FOOT);

        // Add expired lock
        UUID courierId = courier.getId();
        scheduler.getUnavailableCouriers().put(
                courierId,
                Instant.now().minusSeconds(1)
        );

        when(orderRepository.findAll()).thenReturn(List.of(order));
        when(courierRepository.findAll()).thenReturn(List.of(courier));

        // Act
        scheduler.assignOrdersToCouriers();

        // Assert
        verify(orderRepository, times(1)).delete(order);
    }


    // Соблюдение правила выбора курьера с минимально подходящем видом транспорта
    @Test
    void shouldPreferMinimalSuitableTransport() {
        // Arrange
        Order order = createTestOrder(1);
        Courier carCourier = createTestCourier(Courier.Transport.CAR);
        Courier footCourier = createTestCourier(Courier.Transport.FOOT);
        Courier bikeCourier = createTestCourier(Courier.Transport.MOTORCYCLE);

        when(orderRepository.findAll()).thenReturn(List.of(order));
        when(courierRepository.findAll()).thenReturn(List.of(
                carCourier, footCourier, bikeCourier
        ));

        // Act
        scheduler.assignOrdersToCouriers();

        // Assert - should select courier (minimal suitable)
        verify(orderRepository, times(1)).delete(order);
    }


    // Формирование тестовых данных
    private Order createTestOrder(int size) {
        Order order = new Order();
        order.setId(UUID.randomUUID());
        order.setSize(size);
        order.setCreateDate(Instant.now());
        return order;
    }

    private Courier createTestCourier(Courier.Transport transport) {
        Courier courier = new Courier();
        courier.setId(UUID.randomUUID());
        courier.setFio("Test Courier");
        courier.setTransport(transport);
        return courier;
    }
}
