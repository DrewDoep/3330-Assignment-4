package edu.oop.guild.factory;

import edu.oop.guild.model.RealmType;

import java.util.Objects;

// picks the right realm factory for a destination realm
public class RealmFactoryProvider {

    public RealmFactory forRealm(RealmType realmType) {
        Objects.requireNonNull(realmType, "realmType cannot be null");
        return switch (realmType) {
            case SKY -> new SkyRealmFactory();
            case UNDERGROUND -> new UndergroundRealmFactory();
        };
    }
}
