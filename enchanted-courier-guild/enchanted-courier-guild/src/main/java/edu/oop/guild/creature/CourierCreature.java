package edu.oop.guild.creature;

import edu.oop.guild.model.RealmType;

// holds the stats every courier has
public abstract class CourierCreature implements Creature {

    private final String name;
    private final int carryingCapacityKg;
    private final RealmType nativeRealm;

    protected CourierCreature(String name, int carryingCapacityKg, RealmType nativeRealm) {
        this.name = name;
        this.carryingCapacityKg = carryingCapacityKg;
        this.nativeRealm = nativeRealm;
    }

    @Override
    public String name() {
        return name;
    }

    @Override
    public int carryingCapacityKg() {
        return carryingCapacityKg;
    }

    @Override
    public RealmType nativeRealm() {
        return nativeRealm;
    }
}
