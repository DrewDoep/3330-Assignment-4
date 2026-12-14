package edu.oop.guild.seal;

import java.util.Objects;

public class SkyRibbonSeal implements PackageSeal {

    // wrap label in clouds
    @Override
    public String apply(String label) {
        Objects.requireNonNull(label);
        return "☁ " + label + " ☁";
    }

    // ribbon is weaker than stone
    @Override
    public int durability() {
        return 7;
    }
}
