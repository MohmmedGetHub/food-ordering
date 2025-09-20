package edu.iug.food.order.dto;

public record OrderResponse(String orderId, String status, double totalAmount, String createdAt) {}
