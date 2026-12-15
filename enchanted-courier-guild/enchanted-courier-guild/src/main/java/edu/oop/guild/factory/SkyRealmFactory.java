package edu.oop.guild.factory;

import edu.oop.guild.creature.CloudDragon;
import edu.oop.guild.creature.Creature;
import edu.oop.guild.seal.PackageSeal;
import edu.oop.guild.seal.SkyRibbonSeal;

// sky realm family: dragon courier + ribbon seal
public class SkyRealmFactory implements RealmFactory {

    @Override
    public Creature createCourier() {
        return new CloudDragon();
    }

    @Override
    public PackageSeal createSeal() {
        return new SkyRibbonSeal();
    }
}
