package com.jacoobia.immersivezoom.client.config;

import com.jacoobia.immersivezoom.common.Translations;
import com.jacoobia.immersivezoom.common.utils.BeltPlacement;
import net.neoforged.neoforge.common.ModConfigSpec;

import static com.jacoobia.immersivezoom.common.Constants.DEFAULT_BELT_PLACEMENT;
import static com.jacoobia.immersivezoom.common.Constants.DEFAULT_BELT_SWAY;
import static com.jacoobia.immersivezoom.common.Constants.DEFAULT_CREATIVE_SPYGLASS_SLOT_X;
import static com.jacoobia.immersivezoom.common.Constants.DEFAULT_CREATIVE_SPYGLASS_SLOT_Y;
import static com.jacoobia.immersivezoom.common.Constants.DEFAULT_RENDER_BELT_SPYGLASSES;
import static com.jacoobia.immersivezoom.common.Constants.DEFAULT_SHOW_BELT_SPYGLASS;
import static com.jacoobia.immersivezoom.common.Constants.DEFAULT_SPYGLASS_SLOT_X;
import static com.jacoobia.immersivezoom.common.Constants.DEFAULT_SPYGLASS_SLOT_Y;
import static com.jacoobia.immersivezoom.common.Constants.DEFAULT_ZOOM_SOUND;
import static com.jacoobia.immersivezoom.common.Constants.SPYGLASS_SLOT_OFFSET_LIMIT;

public class ClientConfig {

    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public static final ModConfigSpec.EnumValue<BeltPlacement> BELT_PLACEMENT = BUILDER
            .comment(Translations.Config.BELT_PLACEMENT_TOOLTIP)
            .translation(Translations.Config.BELT_PLACEMENT)
            .defineEnum("beltPlacement", DEFAULT_BELT_PLACEMENT);

    public static final ModConfigSpec.BooleanValue SHOW_BELT_SPYGLASS = BUILDER
            .comment(Translations.Config.SHOW_BELT_SPYGLASS_TOOLTIP)
            .translation(Translations.Config.SHOW_BELT_SPYGLASS)
            .define("showBeltSpyglass", DEFAULT_SHOW_BELT_SPYGLASS);

    public static final ModConfigSpec.BooleanValue RENDER_BELT_SPYGLASSES = BUILDER
            .comment(Translations.Config.RENDER_BELT_SPYGLASSES_TOOLTIP)
            .translation(Translations.Config.RENDER_BELT_SPYGLASSES)
            .define("renderBeltSpyglasses", DEFAULT_RENDER_BELT_SPYGLASSES);

    public static final ModConfigSpec.BooleanValue BELT_SWAY = BUILDER
            .comment(Translations.Config.BELT_SWAY_TOOLTIP)
            .translation(Translations.Config.BELT_SWAY)
            .define("beltSway", DEFAULT_BELT_SWAY);

    public static final ModConfigSpec.BooleanValue ZOOM_SOUND = BUILDER
            .comment(Translations.Config.ZOOM_SOUND_TOOLTIP)
            .translation(Translations.Config.ZOOM_SOUND)
            .define("zoomSound", DEFAULT_ZOOM_SOUND);

    public static final ModConfigSpec.IntValue SPYGLASS_SLOT_X = BUILDER
            .comment(Translations.Config.SPYGLASS_SLOT_X_TOOLTIP)
            .translation(Translations.Config.SPYGLASS_SLOT_X)
            .defineInRange("spyglassSlotX", DEFAULT_SPYGLASS_SLOT_X, -SPYGLASS_SLOT_OFFSET_LIMIT, SPYGLASS_SLOT_OFFSET_LIMIT);

    public static final ModConfigSpec.IntValue SPYGLASS_SLOT_Y = BUILDER
            .comment(Translations.Config.SPYGLASS_SLOT_Y_TOOLTIP)
            .translation(Translations.Config.SPYGLASS_SLOT_Y)
            .defineInRange("spyglassSlotY", DEFAULT_SPYGLASS_SLOT_Y, -SPYGLASS_SLOT_OFFSET_LIMIT, SPYGLASS_SLOT_OFFSET_LIMIT);

    public static final ModConfigSpec.IntValue CREATIVE_SPYGLASS_SLOT_X = BUILDER
            .comment(Translations.Config.CREATIVE_SPYGLASS_SLOT_X_TOOLTIP)
            .translation(Translations.Config.CREATIVE_SPYGLASS_SLOT_X)
            .defineInRange("creativeSpyglassSlotX", DEFAULT_CREATIVE_SPYGLASS_SLOT_X, -SPYGLASS_SLOT_OFFSET_LIMIT, SPYGLASS_SLOT_OFFSET_LIMIT);

    public static final ModConfigSpec.IntValue CREATIVE_SPYGLASS_SLOT_Y = BUILDER
            .comment(Translations.Config.CREATIVE_SPYGLASS_SLOT_Y_TOOLTIP)
            .translation(Translations.Config.CREATIVE_SPYGLASS_SLOT_Y)
            .defineInRange("creativeSpyglassSlotY", DEFAULT_CREATIVE_SPYGLASS_SLOT_Y, -SPYGLASS_SLOT_OFFSET_LIMIT, SPYGLASS_SLOT_OFFSET_LIMIT);

    public static final ModConfigSpec SPEC = BUILDER.build();

}
