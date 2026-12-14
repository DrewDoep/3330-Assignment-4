package edu.oop.guild.strategy;

import edu.oop.guild.model.DeliveryRequest;
import edu.oop.guild.model.PackageType;

import java.util.Objects;

public class CarefulDeliveryStrategy implements DeliveryCostStrategy {

    // base + weight + distance + handling by package type
    @Override
    public int estimateCoins(DeliveryRequest request) {
        Objects.requireNonNull(request, "request cannot be null");
        int coins = 20 + 2 * request.getWeightKg() + 2 * request.getDistanceLeagues();
        return coins + handlingFee(request.getPackageType());
    }

    // extra care for delicate goods
    private int handlingFee(PackageType packageType) {
        return switch (packageType) {
            case FOOD -> 0;
            case POTION -> 5;
            case ARTIFACT -> 17;
        };
    }
}
