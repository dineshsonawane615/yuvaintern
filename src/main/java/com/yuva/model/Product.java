package com.yuva.model;

import jakarta.persistence.*;

import java.util.List;
    @Entity
    @Table(name = "products")
    public class Product {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @Column(nullable = false)
        private String name;

        private double price;

        private int stock;

        // One product can be in many orders
        @OneToMany(mappedBy = "product", cascade = CascadeType.ALL)
        private List<Order> orders;

    public Product() {}

    public Product(int id, String name, double price, int stock) {
        this.id = (long) id;
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    public int getId() { return Math.toIntExact(id); }

    public void setId(int id) { this.id = (long) id; }

    public String getName() { return name; }

    public void setName(String name) { this.name = name; }

    public double getPrice() { return price; }

    public void setPrice(double price) { this.price = price; }

    public int getStock() { return stock; }

    public void setStock(int stock) { this.stock = stock; }
}