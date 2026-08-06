package com.example.ecommerce.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CartItemRequest {

    @NotNull(message = "Məhsul ID-si boş ola bilməz")
    private Long productId;

    @NotNull(message = "Say boş ola bilməz")
    @Min(value = 1, message = "Səbətə minimum 1 məhsul əlavə edilə bilər")
    private Integer quantity;
}
