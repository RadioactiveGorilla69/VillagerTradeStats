package com.radioactivegorilla.config;

import org.spongepowered.asm.mixin.Unique;

import java.awt.Color;

public final class VillagerTradeStatsConfig {
    private static final VillagerTradeStatsConfig INSTANCE = new VillagerTradeStatsConfig();

    public boolean showTradeXp = true;
    public boolean showUses = true;
    public boolean showVillagerXp = true;
    public Color highestXpColor = new Color(0xFF09eb10);

    @Unique
    private VillagerTradeStatsConfig config() {
        return VillagerTradeStatsConfig.get();
    }

    public static VillagerTradeStatsConfig get() {
        return INSTANCE;
    }
}