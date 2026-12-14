package edu.oop.guild.seal;

import java.util.Objects;

// shared logic for seals that wrap the label in a symbol
public abstract class SymbolSeal implements PackageSeal {

    private final String symbol;
    private final int durability;

    protected SymbolSeal(String symbol, int durability) {
        this.symbol = symbol;
        this.durability = durability;
    }

    // symbol on both sides of the label
    @Override
    public String apply(String label) {
        Objects.requireNonNull(label, "label cannot be null");
        return symbol + " " + label + " " + symbol;
    }

    @Override
    public int durability() {
        return durability;
    }
}
