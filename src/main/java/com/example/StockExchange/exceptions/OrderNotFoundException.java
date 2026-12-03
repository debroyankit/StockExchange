package com.example.StockExchange.exceptions;

public class OrderNotFoundException extends TradingException {
    
    public OrderNotFoundException(String orderId){
        super("Order not found with id: "+ orderId);
    }
}
