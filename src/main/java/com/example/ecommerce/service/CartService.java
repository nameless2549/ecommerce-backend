package com.example.ecommerce.service;

import com.example.ecommerce.dto.request.CartItemRequest;
import com.example.ecommerce.model.Cart;
import com.example.ecommerce.model.CartItem;
import com.example.ecommerce.model.Product;
import com.example.ecommerce.repository.CartRepository;
import com.example.ecommerce.repository.ProductRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CartService {

    private final CartRepository cartRepository;
    private final ProductRepository productRepository;

    @Transactional
    public void addProductToCart(Long userId, CartItemRequest request) {
        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() -> new RuntimeException("Məhsul tapılmadı! ID: " + request.getProductId()));

        if(product.getStock() < request.getQuantity()) {
            throw new RuntimeException("Stokda kifayət qədər məhsul yoxdur! ID: " + product.getStock());
        }

        Cart cart = cartRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Səbət tapılmadı! User ID: " + userId));

        Optional<CartItem> existingItem = cart.getItems().stream()
                .filter(item -> item.getProduct().getId().equals(product.getId()))
                .findFirst();

        if (existingItem.isPresent()) {
            CartItem item = existingItem.get();
            item.setQuantity(item.getQuantity() + request.getQuantity());
            item.setPrice(item.getQuantity() * product.getPrice());
        } else {

            CartItem newItem = CartItem.builder()
                    .cart(cart)
                    .product(product)
                    .quantity(request.getQuantity())
                    .price(request.getQuantity() * product.getPrice())
                    .build();
            cart.getItems().add(newItem);
        }

        double newTotal = cart.getItems().stream()
                .mapToDouble(CartItem::getPrice)
                .sum();
        cart.setTotalPrice(newTotal);

        cartRepository.save(cart);
    }
}
