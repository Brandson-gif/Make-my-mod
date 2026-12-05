package com.ascension.core;

import java.util.EnumMap;
import java.util.Map;

/** Per-player divine state. Server-authoritative; serialization is added in the MC layer. */
public class DivineData {
    public enum Result { OK, RANK_TOO_LOW, ON_COOLDOWN, NOT_ENOUGH_ENERGY }

    private Rank rank = Rank.MORTAL;
    private double energy = 0;
    private final Map<Ability, Integer> cooldowns = new EnumMap<>(Ability.class);

    public Rank rank() { return rank; }
    public int energy() { return (int) energy; }
    public int maxEnergy() { return rank.maxEnergy; }
    public int cooldownLeft(Ability a) { return cooldowns.getOrDefault(a, 0); }

    public void setRank(Rank r) {
        rank = r;
        energy = Math.min(energy, r.maxEnergy);
    }

    public void addEnergy(int amount) { energy = Math.min(rank.maxEnergy, energy + amount); }

    /** Call once per server tick. */
    public void tick() {
        energy = Math.min(rank.maxEnergy, energy + rank.regenPerSecond / 20.0);
        cooldowns.replaceAll((k, v) -> v - 1);
        cooldowns.values().removeIf(v -> v <= 0);
    }

    public Result tryUse(Ability a) {
        if (!rank.atLeast(a.requiredRank)) return Result.RANK_TOO_LOW;
        if (cooldownLeft(a) > 0) return Result.ON_COOLDOWN;
        if (energy < a.energyCost) return Result.NOT_ENOUGH_ENERGY;
        energy -= a.energyCost;
        cooldowns.put(a, a.cooldownTicks);
        return Result.OK;
    }
}
