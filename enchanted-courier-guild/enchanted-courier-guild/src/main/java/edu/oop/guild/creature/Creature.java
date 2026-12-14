package edu.oop.guild.creature;

import edu.oop.guild.model.DeliveryRequest;
import edu.oop.guild.model.RealmType;

import java.util.Objects;

// common contract for every courier creature
public interface Creature {

    // display name used in plan summaries
    String name();

    // heaviest package it can take
    int carryingCapacityKg();

    // only realm it delivers to
    RealmType nativeRealm();

    // fits own realm and weight limit
    default boolean canCarry(DeliveryRequest request) {
        Objects.requireNonNull(request, "request cannot be null");
        return request.getDestinationRealm() == nativeRealm()
                && request.getWeightKg() <= carryingCapacityKg();
    }
}
