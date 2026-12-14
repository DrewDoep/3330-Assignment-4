package edu.oop.guild.strategy;

import edu.oop.guild.model.DeliveryRequest;

// strategy interface, swap pricing without changing the planner
public interface DeliveryCostStrategy {

    int estimateCoins(DeliveryRequest request);
}
