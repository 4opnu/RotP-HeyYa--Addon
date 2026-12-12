package com.rotpaddon.heyya;

import net.minecraftforge.common.ForgeConfigSpec;

/**
 * Common Hey Ya! addon settings.
 * Ability cooldowns are measured in seconds.
 */
public final class HeyYaConfig {
    private static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();

    public static final ForgeConfigSpec.IntValue MOTIVATION_COOLDOWN_SECONDS;
    public static final ForgeConfigSpec.IntValue ORE_SENSE_COOLDOWN_SECONDS;
    public static final ForgeConfigSpec.IntValue THROW_THIS_COOLDOWN_SECONDS;
    public static final ForgeConfigSpec.IntValue CALM_DOWN_COOLDOWN_SECONDS;
    public static final ForgeConfigSpec.BooleanValue PANIC_EFFECT_ENABLED;
    public static final ForgeConfigSpec.BooleanValue TREMBLING_HANDS_EFFECT_ENABLED;

    public static final ForgeConfigSpec SPEC;

    static {
        BUILDER.push("ability_cooldowns");
        MOTIVATION_COOLDOWN_SECONDS = BUILDER
                .comment("Motivation ability cooldown in seconds.")
                .defineInRange("motivation_seconds", 30, 0, 3600);
        ORE_SENSE_COOLDOWN_SECONDS = BUILDER
                .comment("Ore sense ability cooldown in seconds.")
                .defineInRange("ore_sense_seconds", 20, 0, 3600);
        THROW_THIS_COOLDOWN_SECONDS = BUILDER
                .comment("Throw this ability cooldown in seconds.")
                .defineInRange("throw_this_seconds", 25, 0, 3600);
        CALM_DOWN_COOLDOWN_SECONDS = BUILDER
                .comment("Calm down ability cooldown in seconds.")
                .defineInRange("calm_down_seconds", 75, 0, 3600);
        BUILDER.pop();

        BUILDER.push("effects");
        PANIC_EFFECT_ENABLED = BUILDER
                .comment("Enable or disable the Panic effect.")
                .define("panic_enabled", true);
        TREMBLING_HANDS_EFFECT_ENABLED = BUILDER
                .comment("Enable or disable the Trembling Hands effect.")
                .define("trembling_hands_enabled", true);
        BUILDER.pop();
        SPEC = BUILDER.build();
    }

    private HeyYaConfig() {}
}
