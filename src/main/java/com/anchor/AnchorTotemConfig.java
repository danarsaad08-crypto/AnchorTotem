package com.anchor.anchortotem;

import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

/** Small local config. The Cloth Config screen edits these values. */
public final class AnchorTotemConfig {
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("anchortotem.properties");

    public static int x = 5;
    public static int y = 5;
    public static int textColor = 0xFFFFFFFF;

    private AnchorTotemConfig() {}

    public static void load() {
        if (!Files.exists(FILE)) {
            save();
            return;
        }

        Properties properties = new Properties();
        try (InputStream input = Files.newInputStream(FILE)) {
            properties.load(input);
            x = Math.max(0, Integer.parseInt(properties.getProperty("x", "5")));
            y = Math.max(0, Integer.parseInt(properties.getProperty("y", "5")));
            textColor = (int) Long.parseLong(properties.getProperty("textColor", "4294967295"));
        } catch (IOException | NumberFormatException ignored) {
            x = 5;
            y = 5;
            textColor = 0xFFFFFFFF;
        }
    }

    public static void save() {
        Properties properties = new Properties();
        properties.setProperty("x", Integer.toString(x));
        properties.setProperty("y", Integer.toString(y));
        properties.setProperty("textColor", Long.toString(Integer.toUnsignedLong(textColor)));
        try {
            Files.createDirectories(FILE.getParent());
            try (OutputStream output = Files.newOutputStream(FILE)) {
                properties.store(output, "AnchorTotem HUD settings");
            }
        } catch (IOException exception) {
            System.err.println("[AnchorTotem] Could not save config: " + exception.getMessage());
        }
    }
}
