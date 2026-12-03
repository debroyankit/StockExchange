package com.example.StockExchange.services;

import java.util.List;

import com.example.StockExchange.models.Order;
import com.example.StockExchange.models.Trade;

public interface OrderMatchingStrategy {
    String getStrategyName();

    List<Trade> matchOrders(Order newOrder, List<Order> existingOrders);

}
