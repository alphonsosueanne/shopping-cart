package com.se.shopping_cart.service;

import com.se.shopping_cart.model.CartItem;
import com.se.shopping_cart.model.Product;
import com.se.shopping_cart.repository.CartItemRepository;
import com.se.shopping_cart.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CartService {

    @Autowired
    private CartItemRepository cartItemRepo;

    @Autowired
    private ProductRepository productRepo;

    public List<Product> getAllProducts() {
        return productRepo.findAll();
    }

    public Product addProduct(Product product) {
        return productRepo.save(product);
    }

    public List<CartItem> getAllCartItems() {
        return cartItemRepo.findAll();
    }

    public CartItem addToCart(Long productId, int quantity) {
        Product product = productRepo.findById(productId).orElseThrow(() -> new RuntimeException("Product not found"));
        CartItem item = new CartItem();
        item.setProduct(product);
        item.setQuantity(quantity);
        return cartItemRepo.save(item);
    }

    public void removeCartItem(Long id) {
        cartItemRepo.deleteById(id);
    }

    public double getCartTotal() {
        return cartItemRepo.findAll()
                .stream()
                .mapToDouble(item -> item.getProduct().getPrice() * item.getQuantity())
                .sum();
    }
}