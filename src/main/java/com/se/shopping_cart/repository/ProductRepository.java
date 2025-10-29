package com.se.shopping_cart.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.se.shopping_cart.model.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
}