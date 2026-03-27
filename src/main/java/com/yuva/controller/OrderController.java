package com.yuva.controller;

import com.yuva.model.Order;
import com.yuva.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    // CREATE ORDER
    @PostMapping
    public ResponseEntity<?> createOrder(@RequestBody Order order){

        if(order == null){
            return ResponseEntity.badRequest().body("Order cannot be null");
        }

        try {
            service.createOrder(order);
            return ResponseEntity.ok("Order created successfully");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // GET ORDERS
    @GetMapping
    public ResponseEntity<List<Order>> getOrders(){
        return ResponseEntity.ok(service.getOrders());
    }
}