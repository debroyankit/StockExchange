package com.example.StockExchange.models;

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

    @NotBlank(message = "buyer order id required")
    private String buyerOrderId;

    @NotBlank(message = "seller order id required")
    private String sellerOrderId;
    
    @NotBlank(message = "stock id required")
    private String stockId;

    @NotNull (message = "quantity required")
    private double quantity;

    @NotNull (message = "price required")
    private double price;
}
