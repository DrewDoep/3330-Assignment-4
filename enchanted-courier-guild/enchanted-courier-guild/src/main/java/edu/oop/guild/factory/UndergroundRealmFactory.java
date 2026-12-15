package edu.oop.guild.factory;

import edu.oop.guild.creature.Creature;
import edu.oop.guild.creature.TunnelMole;
import edu.oop.guild.seal.GlowStoneSeal;
import edu.oop.guild.seal.PackageSeal;

// underground realm family: mole courier + glow stone seal
public class UndergroundRealmFactory implements RealmFactory {

    @Override
    public Creature createCourier() {
        return new TunnelMole();
    }

    @Override
    public PackageSeal createSeal() {
        return new GlowStoneSeal();
    }
}
