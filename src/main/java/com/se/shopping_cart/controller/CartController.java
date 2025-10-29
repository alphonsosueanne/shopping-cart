package com.se.shopping_cart.controller;

import com.se.shopping_cart.model.CartItem;
import com.se.shopping_cart.model.Product;
import com.se.shopping_cart.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
public class CartController {

    @Autowired
    private CartService cartService;

    // Products
    @GetMapping("/products")
    public List<Product> getAllProducts() {
        return cartService.getAllProducts();
    }

    @PostMapping("/products")
    public Product addProduct(@RequestBody Product product) {
        return cartService.addProduct(product);
    }

    // Cart
    @GetMapping("/cart")
    public List<CartItem> getAllCartItems() {
        return cartService.getAllCartItems();
    }

    @PostMapping("/cart/{productId}")
    public CartItem addToCart(@PathVariable Long productId, @RequestParam int quantity) {
        return cartService.addToCart(productId, quantity);
    }

    @DeleteMapping("/cart/{id}")
    public void removeCartItem(@PathVariable Long id) {
        cartService.removeCartItem(id);
    }

    @GetMapping("/cart/total")
    public double getCartTotal() {
        return cartService.getCartTotal();
    }
}