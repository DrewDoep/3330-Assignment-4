package edu.oop.guild.strategy;

import edu.oop.guild.model.DeliveryRequest;

import java.util.Objects;

public class StandardDeliveryStrategy implements DeliveryCostStrategy {

    // base + weight + distance, fragile fee
    @Override
    public int estimateCoins(DeliveryRequest request) {
        Objects.requireNonNull(request, "request cannot be null");
        int coins = 10 + request.getWeightKg() + 2 * request.getDistanceLeagues();
        return request.isFragile() ? coins + 5 : coins;
    }
}
