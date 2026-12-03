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
public class Order {
    @Builder.Default
    private String orderId = UUID.randomUUID().toString();

    @NotBlank(message = "user id required")
    private String userId;

    @NotNull(message = "order type required")
    private OrderType orderType;
    

    @NotBlank(message = "stock id required")
    private String stockId;

    @NotBlank(message = "quantity required")
    private String quantity;

    @NotNull(message = "price required")
    private double price;

    @Builder.Default
    private OrderStatus orderStatus = OrderStatus.ACCEPTED;

    @Builder.Default
    private int filledQuantity = 0;

    @Builder.Default
    private int remainingQuantity = 0;

    @Builder.Default
    private LocalDateTime orderAcceptedTimeStamp = LocalDateTime.now();
    
}
