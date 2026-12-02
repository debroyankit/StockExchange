package com.example.StockExchange.models;

import java.time.LocalDateTime;
import java.util.UUID;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder 
@NoArgsConstructor 
@AllArgsConstructor 
@Data 
public class Trade {
    @Builder.Default
    private String orderId = UUID.randomUUID().toString();

    @NotBlank(message = "user id required")
    private String buyerOrderId;

    @NotBlank(message = "user id required")
    private String sellerOrderId;
    
    @NotBlank(message = "user id required")
    private String stockId;

    @NotNull (message = "user id required")
    private double quantity;

    @NotNull (message = "user id required")
    private double price;
}
