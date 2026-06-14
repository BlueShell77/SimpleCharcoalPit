package com.blueshell.simplecharcoalpit;

import net.neoforged.neoforge.common.ModConfigSpec;

// Configuration for the Simple Charcoal Pit mod.
public class Config {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public static final ModConfigSpec.IntValue CHARRING_TIME = BUILDER
            .comment("Base time in ticks for a sealed, lit pit to finish turning into charcoal (20 ticks = 1 second).",
                    "This is the cook time for a pit containing a single log; a high value keeps tiny pits inefficient.")
            .defineInRange("charringTime", 1200, 20, 1_000_000);

    public static final ModConfigSpec.IntValue CHARRING_TIME_PER_LOG = BUILDER
            .comment("Extra ticks added to the cook time for each additional log in the same pit.",
                    "Larger pits take proportionally longer to finish. Set to 0 for a fixed cook time.")
            .defineInRange("charringTimePerLog", 100, 0, 1_000_000);

    public static final ModConfigSpec.IntValue BURNOUT_TIME = BUILDER
            .comment("Time in ticks an exposed (uncovered) burning log survives before burning away to nothing.")
            .defineInRange("burnoutTime", 600, 20, 1_000_000);

    public static final ModConfigSpec.BooleanValue REQUIRE_STURDY_COVER = BUILDER
            .comment("If true, only full, solid (sturdy) block faces count towards sealing the pit.")
            .define("requireSturdyCover", true);

    static final ModConfigSpec SPEC = BUILDER.build();
}
