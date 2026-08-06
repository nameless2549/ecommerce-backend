package com.example.ecommerce.controller;

import com.example.ecommerce.dto.request.CartItemRequest;
import com.example.ecommerce.service.CartService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/carts")
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;

    @PostMapping("/{userId}/add")
    public ResponseEntity<String> addProductToCart(
            @PathVariable Long userId,
            @Valid @RequestBody CartItemRequest request) {

        cartService.addProductToCart(userId, request);
        return ResponseEntity.ok("Məhsul səbətə uğurla əlavə edildi!");
    }
}
