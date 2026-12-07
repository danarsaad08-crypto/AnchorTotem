package com.anchor.anchortotem;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.text.Text;

/** Client entrypoint for AnchorTotem. */
public final class AnchorTotemClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        AnchorTotemConfig.load();

        // The callback runs on the client and does not require a server-side mod.
        HudRenderCallback.EVENT.register((drawContext, tickCounter) -> {
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.player == null || client.world == null || client.options.hudHidden) {
                return;
            }

            int total = countTotems(client);
            Text label = Text.literal("Totem Counter: " + total);
            drawContext.drawTextWithShadow(
                    client.textRenderer,
                    label,
                    AnchorTotemConfig.x,
                    AnchorTotemConfig.y,
                    AnchorTotemConfig.textColor
            );
        });
    }

    private static int countTotems(MinecraftClient client) {
        int total = 0;
        var inventory = client.player.getInventory();

        // main contains all 36 normal inventory slots, including the hotbar.
        for (ItemStack stack : inventory.main) {
            if (stack.isOf(Items.TOTEM_OF_UNDYING)) {
                total += stack.getCount();
            }
        }

        // Include the offhand as part of the player's carried inventory.
        for (ItemStack stack : inventory.offHand) {
            if (stack.isOf(Items.TOTEM_OF_UNDYING)) {
                total += stack.getCount();
            }
        }

        return total;
    }
}
