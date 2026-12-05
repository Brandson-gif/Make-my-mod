package com.ascension.core;

/** The six divine ranks. Pure Java: no Minecraft dependencies. */
public enum Rank {
    MORTAL("Mortal", 0, 0.0),
    AWAKENED("Awakened", 100, 1.0),
    ANGEL("Angel", 300, 2.5),
    ARCHANGEL("Archangel", 800, 5.0),
    DEMIGOD("Demigod", 2000, 10.0),
    GOD("God", 1_000_000, 100.0);

    public final String title;
    public final int maxEnergy;
    public final double regenPerSecond;

    Rank(String title, int maxEnergy, double regenPerSecond) {
        this.title = title;
        this.maxEnergy = maxEnergy;
        this.regenPerSecond = regenPerSecond;
    }

    public boolean atLeast(Rank other) { return ordinal() >= other.ordinal(); }

    public Rank next() { return this == GOD ? null : values()[ordinal() + 1]; }
}
