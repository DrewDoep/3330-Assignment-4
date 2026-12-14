package edu.oop.guild.strategy;

import edu.oop.guild.model.DeliveryRequest;

import java.util.Objects;

public class ExpressDeliveryStrategy implements DeliveryCostStrategy {

    private static final int BASE_COINS = 25;
    private static final int COINS_PER_KG = 2;
    private static final int COINS_PER_LEAGUE = 4;
    private static final int FRAGILE_FEE = 10;

    // higher base and rates, bigger fragile fee
    @Override
    public int estimateCoins(DeliveryRequest request) {
        Objects.requireNonNull(request, "request cannot be null");
        int coins = BASE_COINS
                + COINS_PER_KG * request.getWeightKg()
                + COINS_PER_LEAGUE * request.getDistanceLeagues();
        return request.isFragile() ? coins + FRAGILE_FEE : coins;
    }
}
