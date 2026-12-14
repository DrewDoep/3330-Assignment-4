package edu.oop.guild.strategy;

import edu.oop.guild.model.DeliveryRequest;

import java.util.Objects;

public class ExpressDeliveryStrategy implements DeliveryCostStrategy {

    // higher base and rates, bigger fragile fee
    @Override
    public int estimateCoins(DeliveryRequest request) {
        Objects.requireNonNull(request, "request cannot be null");
        int coins = 25 + 2 * request.getWeightKg() + 4 * request.getDistanceLeagues();
        return request.isFragile() ? coins + 10 : coins;
    }
}
