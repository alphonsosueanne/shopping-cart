package com.se.shopping_cart.repository;



import org.springframework.data.jpa.repository.JpaRepository;
import com.se.shopping_cart.model.CartItem;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {
}
