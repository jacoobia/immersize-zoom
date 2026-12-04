package com.jacoobia.immersivezoom.client.event;

import com.jacoobia.immersivezoom.client.config.ClientConfig;
import com.jacoobia.immersivezoom.common.container.SpyglassSlot;
import com.jacoobia.immersivezoom.mixin.accessors.SlotAccessor;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ContainerScreenEvent;
import net.neoforged.neoforge.client.event.ScreenEvent;

import static com.jacoobia.immersivezoom.common.Constants.MOD_ID;

/**
 * Places the spyglass slot where the client config puts it and draws its frame there
 */
@EventBusSubscriber(modid = MOD_ID, bus = EventBusSubscriber.Bus.GAME, value = Dist.CLIENT)
public class ClientScreenSubscriber {

    private static final ResourceLocation CREATIVE_INVENTORY_TAB =
            ResourceLocation.withDefaultNamespace("textures/gui/container/creative_inventory/tab_inventory.png");

    private static final int SLOT_FRAME_SIZE = 18;

    /**
     * Moves the client's copy of the slot each time the inventory opens, so config changes apply on the next open
     */
    @SubscribeEvent
    public static void onScreenInit(ScreenEvent.Init.Post event) {
        if (!(event.getScreen() instanceof InventoryScreen screen)) return;
        screen.getMenu().slots.stream()
                .filter(SpyglassSlot.class::isInstance)
                .forEach(slot -> {
                    ((SlotAccessor) slot).setX(ClientConfig.SPYGLASS_SLOT_X.get());
                    ((SlotAccessor) slot).setY(ClientConfig.SPYGLASS_SLOT_Y.get());
                });
    }

    @SubscribeEvent
    public static void onContainerBackground(ContainerScreenEvent.Render.Background event) {
        AbstractContainerScreen<?> screen = event.getContainerScreen();
        GuiGraphics graphics = event.getGuiGraphics();
        int left = screen.getGuiLeft();
        int top = screen.getGuiTop();

        // The frame sits 1px up and left of the slot's item position
        if (screen instanceof CreativeModeInventoryScreen creative) {
            if (!creative.isInventoryOpen()) return;
            graphics.blit(CREATIVE_INVENTORY_TAB,
                    left + ClientConfig.CREATIVE_SPYGLASS_SLOT_X.get() - 1, top + ClientConfig.CREATIVE_SPYGLASS_SLOT_Y.get() - 1,
                    34, 19, SLOT_FRAME_SIZE, SLOT_FRAME_SIZE);
        } else if (screen instanceof InventoryScreen) {
            graphics.blit(AbstractContainerScreen.INVENTORY_LOCATION,
                    left + ClientConfig.SPYGLASS_SLOT_X.get() - 1, top + ClientConfig.SPYGLASS_SLOT_Y.get() - 1,
                    76, 61, SLOT_FRAME_SIZE, SLOT_FRAME_SIZE);
        }
    }

}
