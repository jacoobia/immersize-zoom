package com.jacoobia.immersivezoom.common;

import com.jacoobia.immersivezoom.common.utils.BeltPlacement;
import net.minecraft.network.chat.Component;

import java.util.Locale;

public class Translations {

    public static class Keybindings {
        public static final String CATEGORY = "key.immersive_zoom.keybinds.category";
        public static final String ZOOM = "key.immersive_zoom.keybinds.keybind.zoom";
        public static final String QUICK_ZOOM = "key.immersive_zoom.keybinds.keybind.quick_zoom";
    }

    public static class Tooltips {
        public static Component zoomLevel(float zoom) {
            return Component.translatable("tooltip.immersive_zoom.zoom_level", String.format(Locale.ROOT, "%.1f", zoom));
        }
    }

    public static class Config {
        public static final String BELT_PLACEMENT = "immersive_zoom.configuration.beltPlacement";
        public static final String BELT_PLACEMENT_TOOLTIP = "immersive_zoom.configuration.beltPlacement.tooltip";
        public static final String SHOW_BELT_SPYGLASS = "immersive_zoom.configuration.showBeltSpyglass";
        public static final String SHOW_BELT_SPYGLASS_TOOLTIP = "immersive_zoom.configuration.showBeltSpyglass.tooltip";
        public static final String RENDER_BELT_SPYGLASSES = "immersive_zoom.configuration.renderBeltSpyglasses";
        public static final String RENDER_BELT_SPYGLASSES_TOOLTIP = "immersive_zoom.configuration.renderBeltSpyglasses.tooltip";
        public static final String BELT_SWAY = "immersive_zoom.configuration.beltSway";
        public static final String BELT_SWAY_TOOLTIP = "immersive_zoom.configuration.beltSway.tooltip";
        public static final String ZOOM_SOUND ="immersive_zoom.configuration.zoomSound";
        public static final String ZOOM_SOUND_TOOLTIP = "immersive_zoom.configuration.zoomSound.tooltip";
        public static final String SPYGLASS_SLOT_X = "immersive_zoom.configuration.spyglassSlotX";
        public static final String SPYGLASS_SLOT_X_TOOLTIP = "immersive_zoom.configuration.spyglassSlotX.tooltip";
        public static final String SPYGLASS_SLOT_Y = "immersive_zoom.configuration.spyglassSlotY";
        public static final String SPYGLASS_SLOT_Y_TOOLTIP = "immersive_zoom.configuration.spyglassSlotY.tooltip";
        public static final String CREATIVE_SPYGLASS_SLOT_X = "immersive_zoom.configuration.creativeSpyglassSlotX";
        public static final String CREATIVE_SPYGLASS_SLOT_X_TOOLTIP = "immersive_zoom.configuration.creativeSpyglassSlotX.tooltip";
        public static final String CREATIVE_SPYGLASS_SLOT_Y = "immersive_zoom.configuration.creativeSpyglassSlotY";
        public static final String CREATIVE_SPYGLASS_SLOT_Y_TOOLTIP = "immersive_zoom.configuration.creativeSpyglassSlotY.tooltip";

        public static Component beltPlacement(BeltPlacement placement) {
            return Component.translatable(BELT_PLACEMENT + "." + placement.name().toLowerCase(Locale.ROOT));
        }
    }

    public static class Lore {
        public static Component attuneLore = Component.translatable("lore.immersive_zoom.attune");
        public static Component midnight = Component.translatable("lore.immersive_zoom.midnight");
        public static Component mined = Component.translatable("lore.immersive_zoom.mined");
        public static Component unattunedTooltip = Component.translatable("lore.immersive_zoom.unattuned_tooltip");
    }

    public static class Advancements {
        public static Component rootName = Component.translatable("advancements.immersive_zoom.root.title");
        public static Component rootDescription = Component.translatable("advancements.immersive_zoom.root.description");

        public static Component unattunedAmethyst = Component.translatable("advancements.immersive_zoom.unattuned_amethyst.title");
        public static Component unattunedAmethystDescription = Component.translatable("advancements.immersive_zoom.unattuned_amethyst.description");

        public static Component attunedAmethyst = Component.translatable("advancements.immersive_zoom.attuned_amethyst.title");
        public static Component attunedAmethystDescription = Component.translatable("advancements.immersive_zoom.attuned_amethyst.description");

        public static Component copperFocus = Component.translatable("advancements.immersive_zoom.copper_focus.title");
        public static Component copperFocusDescription = Component.translatable("advancements.immersive_zoom.copper_focus.description");

        public static Component attunedSpyglassName = Component.translatable("advancements.immersive_zoom.attuned_spyglass.title");
        public static Component attunedSpyglassDescription = Component.translatable("advancements.immersive_zoom.attuned_spyglass.description");
    }

}
