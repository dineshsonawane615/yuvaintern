package com.yuva.service;

import com.yuva.model.Order;
import com.yuva.model.Product;
import com.yuva.repo.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    private final OrderRepository repository;

    public OrderService(OrderRepository repository) {
        this.repository = repository;
    }

    // CREATE ORDER
    public void createOrder(Order order){

        if(order.getProduct() == null){
            throw new RuntimeException("Product required");
        }

        if(order.getQuantity() <= 0){
            throw new RuntimeException("Invalid quantity");
        }

        Product product = order.getProduct();

        if(product.getStock() < order.getQuantity()){
            throw new RuntimeException("Not enough stock");
        }

        product.setStock(product.getStock() - order.getQuantity());

        repository.save(order); //  SAVE IN DB
    }

    public List<Order> getOrders(){
        return repository.findAll();
    }
}