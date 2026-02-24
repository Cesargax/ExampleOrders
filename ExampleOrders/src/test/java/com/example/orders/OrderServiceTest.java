/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

package com.example.orders;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class OrderServiceTest {

    @Test
    void shouldSaveOrder() {

        IOrderRepository repo = mock(IOrderRepository.class);

        when(repo.save(any())).thenReturn(1);

        OrderService service = new OrderService(repo);

        Order order = new Order();

        service.processOrder(order);

        verify(repo, times(1)).save(order);
    }
}