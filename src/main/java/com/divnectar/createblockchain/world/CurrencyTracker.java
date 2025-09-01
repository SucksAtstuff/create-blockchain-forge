package com.divnectar.createblockchain.world;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.saveddata.SavedData;
import org.jetbrains.annotations.NotNull;

public class CurrencyTracker extends SavedData {

    private int totalMined = 0;
    private static final String TAG_NAME = "currency_tracker";

    public CurrencyTracker() {}

    public static CurrencyTracker load(CompoundTag tag) {
        CurrencyTracker tracker = new CurrencyTracker();
        tracker.totalMined = tag.getInt("totalMined");
        return tracker;
    }

    public static CurrencyTracker get(ServerLevel level) {
        return level.getDataStorage().computeIfAbsent(CurrencyTracker::load, CurrencyTracker::new, TAG_NAME);
    }

    @Override
    public @NotNull CompoundTag save(@NotNull CompoundTag tag) {
        tag.putInt("totalMined", totalMined);
        return tag;
    }

    public int getTotalMined() {
        return this.totalMined;
    }

    public void incrementMined() {
        this.totalMined++;
        setDirty();
    }
}
