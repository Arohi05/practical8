package com.example.reactivedemo.service;

import com.example.reactivedemo.model.Product;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {
    private final List<Product> productList = new ArrayList<>();

    public ProductService() {
        productList.add(new Product("1", "Pen", 10.0));
        productList.add(new Product("2", "Notebook", 25.5));
        productList.add(new Product("3", "Pencil", 5.0));
    }

    public Flux<Product> getAllProducts() {
        return Flux.fromIterable(productList);
    }

    public Mono<Product> getProductById(String id) {
        return Flux.fromIterable(productList)
                   .filter(product -> product.getId().equals(id))
                   .next();
    }
}
