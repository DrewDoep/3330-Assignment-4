package edu.oop.guild.factory;

import edu.oop.guild.creature.Creature;
import edu.oop.guild.seal.PackageSeal;

// abstract factory: builds a matching courier + seal family for one realm
public interface RealmFactory {

    Creature createCourier();

    PackageSeal createSeal();
}
