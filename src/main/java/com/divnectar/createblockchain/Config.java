package com.divnectar.createblockchain;

import net.minecraftforge.common.ForgeConfigSpec;

public class Config {
    private static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();

    public static final ForgeConfigSpec.IntValue BASE_ENERGY_PER_COIN = BUILDER
            .comment("Base FE required to mine one coin.")
            .defineInRange("baseEnergyPerCoin", 830000, 1, Integer.MAX_VALUE);

    public static final ForgeConfigSpec.IntValue DIFFICULTY_BONUS = BUILDER
            .comment("Additional FE added per difficulty increase.")
            .defineInRange("difficultyBonus", 10000, 1, Integer.MAX_VALUE);

    public static final ForgeConfigSpec.IntValue DIFFICULTY_INTERVAL = BUILDER
            .comment("Coins mined before difficulty increases.")
            .defineInRange("difficultyInterval", 110, 1, Integer.MAX_VALUE);

    public static final ForgeConfigSpec.IntValue MAX_ENERGY_CONSUMPTION = BUILDER
            .comment("Max FE consumed per tick.")
            .defineInRange("maxEnergyConsumption", 4096, 1, Integer.MAX_VALUE);

    public static final ForgeConfigSpec.IntValue ENERGY_CAPACITY = BUILDER
            .comment("Total FE storage capacity.")
            .defineInRange("energyCapacity", 100000, 1, Integer.MAX_VALUE);

    public static final ForgeConfigSpec.ConfigValue<String> COIN_TO_GENERATE = BUILDER
            .comment("Coin type to generate: SPUR, BEVEL, SPROCKET, COG, CROWN, SUN.")
            .define("coinToGenerate", "SPUR");

    public static final ForgeConfigSpec SPEC = BUILDER.build();
}
