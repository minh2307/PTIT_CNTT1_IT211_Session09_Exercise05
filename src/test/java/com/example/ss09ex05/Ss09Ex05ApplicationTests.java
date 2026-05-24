package com.example.ss09ex05;

import com.example.ss09ex05.service.OrderService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertThrows;

@SpringBootTest
class Ss09Ex05ApplicationTests {

    @Autowired
    private OrderService orderService;

    @Test
    void contextLoads() {
    }

    @Test
    void testCreateOrderExceptionLoggedByAspect() {
        assertThrows(RuntimeException.class, () -> orderService.createOrder());
    }

}
