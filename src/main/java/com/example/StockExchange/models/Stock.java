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
public class Stock {
    @Builder.Default
    private String stockId = UUID.randomUUID().toString();

    @NotBlank(message = "stock name required")
    private String stockName;

    @NotBlank(message = "stock symbol required")
    private String stockSymbol;

    @NotNull(message = "stock price required")
    private double stockPrice;    
}
