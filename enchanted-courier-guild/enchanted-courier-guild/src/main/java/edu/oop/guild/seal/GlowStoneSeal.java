package edu.oop.guild.seal;

import java.util.Objects;

public class GlowStoneSeal implements PackageSeal {

    // wrap label in glow stones
    @Override
    public String apply(String label) {
        Objects.requireNonNull(label, "label cannot be null");
        return "◆ " + label + " ◆";
    }

    // stone holds up better underground
    @Override
    public int durability() {
        return 12;
    }
}
