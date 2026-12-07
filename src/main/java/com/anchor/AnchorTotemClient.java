
package com.anchor;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.Identifier;

public class AnchorTotemClient implements ClientModInitializer {

    // HUD position (modifiable by the config screen)
    public static int hudX = 8;
    public static int hudY = 8;

    @Override
    public void onInitializeClient() {
        HudElementRegistry.addLast(
            Identifier.of("anchortotem", "totem_counter"),
            AnchorTotemClient::renderHud
        );
    }

    private static void renderHud(DrawContext context, RenderTickCounter tickCounter) {
        MinecraftClient client = MinecraftClient.getInstance();

        // Only display when the player is in-game
        if (client.player == null || client.world == null) {
            return;
        }

        PlayerInventory inventory = client.player.getInventory();

        int totemCount = 0;

        // Count Totems in every inventory slot, including offhand
        for (int i = 0; i < inventory.size(); i++) {
            ItemStack stack = inventory.getStack(i);

            if (stack.isOf(Items.TOTEM_OF_UNDYING)) {
                totemCount += stack.getCount();
            }
        }

        String text = "Totem Counter: " + totemCount;

        context.drawTextWithShadow(
            client.textRenderer,
            text,
            hudX,
            hudY,
            0xFFFFFF
        );
    }
}
