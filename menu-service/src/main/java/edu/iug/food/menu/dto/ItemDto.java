package edu.iug.food.menu.dto;

public record ItemDto(String itemId, String restaurantId, String name, String description, double price, boolean available, String lastUpdated) {}
