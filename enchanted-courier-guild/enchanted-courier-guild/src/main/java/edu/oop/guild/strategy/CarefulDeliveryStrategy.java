package edu.oop.guild.strategy;

import edu.oop.guild.model.DeliveryRequest;
import edu.oop.guild.model.PackageType;

import java.util.Objects;

public class CarefulDeliveryStrategy implements DeliveryCostStrategy {

    private static final int BASE_COINS = 20;
    private static final int COINS_PER_KG = 2;
    private static final int COINS_PER_LEAGUE = 2;

    // base + weight + distance + handling by package type
    @Override
    public int estimateCoins(DeliveryRequest request) {
        Objects.requireNonNull(request, "request cannot be null");
        int coins = BASE_COINS
                + COINS_PER_KG * request.getWeightKg()
                + COINS_PER_LEAGUE * request.getDistanceLeagues();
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
