package com.anchor.anchortotem;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import me.shedaniel.clothconfig2.api.ConfigBuilder;
import me.shedaniel.clothconfig2.api.ConfigCategory;
import me.shedaniel.clothconfig2.api.ConfigEntryBuilder;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

/** Adds the AnchorTotem settings screen to Mod Menu using Cloth Config. */
public final class AnchorTotemModMenu implements ModMenuApi {
    @Override
    public ConfigScreenFactory<?> getModConfigScreenFactory() {
        return AnchorTotemModMenu::createConfigScreen;
    }

    private static Screen createConfigScreen(Screen parent) {
        ConfigBuilder builder = ConfigBuilder.create()
                .setParentScreen(parent)
                .setTitle(Text.literal("AnchorTotem Settings"));

        ConfigCategory hud = builder.getOrCreateCategory(Text.literal("HUD"));
        ConfigEntryBuilder entries = builder.entryBuilder();

        hud.addEntry(entries.startIntField(Text.literal("X position"), AnchorTotemConfig.x)
                .setDefaultValue(5)
                .setMin(0)
                .setSaveConsumer(value -> AnchorTotemConfig.x = value)
                .build());

        hud.addEntry(entries.startIntField(Text.literal("Y position"), AnchorTotemConfig.y)
                .setDefaultValue(5)
                .setMin(0)
                .setSaveConsumer(value -> AnchorTotemConfig.y = value)
                .build());

        builder.setSavingRunnable(AnchorTotemConfig::save);
        return builder.build();
    }
}
