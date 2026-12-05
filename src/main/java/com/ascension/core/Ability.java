package com.ascension.core;

/** Ability definitions: rank gate, energy cost, cooldown (ticks). */
public enum Ability {
    DIVINE_HEAL("Divine Healing", Rank.ANGEL, 40, 100),
    HOLY_LIGHTNING("Holy Lightning", Rank.ANGEL, 60, 160),
    DIVINE_SHIELD("Divine Shield", Rank.ANGEL, 50, 400),
    SMITE("Smite", Rank.ANGEL, 35, 80),
    HOLY_EXPLOSION("Holy Explosion", Rank.ANGEL, 90, 300),
    GOLDEN_BLAST("Golden Energy Blast", Rank.ANGEL, 25, 40),
    JUDGMENT("Divine Judgment", Rank.ARCHANGEL, 200, 600),
    METEOR_STRIKE("Heavenly Meteor Strike", Rank.ARCHANGEL, 300, 900),
    TIME_SLOW("Time Manipulation", Rank.ARCHANGEL, 250, 1200),
    GRAVITY_CONTROL("Gravity Control", Rank.DEMIGOD, 150, 200),
    FLOATING_ISLAND("Floating Island", Rank.DEMIGOD, 500, 1200);

    public final String displayName;
    public final Rank requiredRank;
    public final int energyCost;
    public final int cooldownTicks;

    Ability(String displayName, Rank requiredRank, int energyCost, int cooldownTicks) {
        this.displayName = displayName;
        this.requiredRank = requiredRank;
        this.energyCost = energyCost;
        this.cooldownTicks = cooldownTicks;
    }
}
