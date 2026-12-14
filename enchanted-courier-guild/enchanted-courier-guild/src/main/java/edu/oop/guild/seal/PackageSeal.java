package edu.oop.guild.seal;

// seal that decorates a package label
public interface PackageSeal {

    String apply(String label);

    // how tough the seal is
    int durability();
}
