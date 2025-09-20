package edu.iug.food.order.dto;

import java.util.List;

public record OrderRequest(String customerId, String restaurantId, List<Item> items, DeliveryAddress deliveryAddress, String paymentMethod, String notes) {
    public static record Item(String itemId, int quantity) {}
    public static record DeliveryAddress(String line1, String city, String postalCode) {}
}
