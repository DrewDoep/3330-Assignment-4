package edu.oop.guild.service;

import edu.oop.guild.creature.Creature;
import edu.oop.guild.factory.RealmFactory;
import edu.oop.guild.log.GuildLog;
import edu.oop.guild.model.DeliveryPlan;
import edu.oop.guild.model.DeliveryRequest;
import edu.oop.guild.seal.PackageSeal;
import edu.oop.guild.strategy.DeliveryCostStrategy;

import java.util.Objects;

// builds delivery plans from a realm factory, a cost strategy and the guild log
public class DeliveryPlanner {

    private final RealmFactory realmFactory;
    private final DeliveryCostStrategy costStrategy;
    private final GuildLog guildLog;

    public DeliveryPlanner(RealmFactory realmFactory, DeliveryCostStrategy costStrategy, GuildLog guildLog) {
        this.realmFactory = Objects.requireNonNull(realmFactory, "realmFactory cannot be null");
        this.costStrategy = Objects.requireNonNull(costStrategy, "costStrategy cannot be null");
        this.guildLog = Objects.requireNonNull(guildLog, "guildLog cannot be null");
    }

    // check the courier first so a failed plan never reaches the log
    public DeliveryPlan plan(DeliveryRequest request) {
        Objects.requireNonNull(request, "request cannot be null");

        Creature courier = realmFactory.createCourier();
        if (!courier.canCarry(request)) {
            throw new IllegalStateException(courier.name() + " cannot carry this package");
        }

        PackageSeal seal = realmFactory.createSeal();
        String sealedLabel = seal.apply(request.getPackageType().label()
                + " to " + request.getDestinationRealm().displayName());
        int price = costStrategy.estimateCoins(request);

        DeliveryPlan plan = new DeliveryPlan(request, courier, sealedLabel, price);
        guildLog.record(plan.summary());
        return plan;
    }
}
