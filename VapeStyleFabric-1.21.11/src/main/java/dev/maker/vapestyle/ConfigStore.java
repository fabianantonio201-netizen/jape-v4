package dev.maker.vapestyle;

import net.fabricmc.loader.api.FabricLoader;
import java.io.*;
import java.nio.file.Path;
import java.util.Properties;

public final class ConfigStore {
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("vapestyle.properties");

    public static void save(ModuleManager manager) {
        Properties p = new Properties();
        for (Module m : manager.all()) p.setProperty("module." + m.name(), Boolean.toString(m.enabled()));
        try (OutputStream out = new FileOutputStream(FILE.toFile())) {
            p.store(out, "VapeStyle client configuration");
        } catch (IOException e) {
            System.err.println("[VapeStyle] Could not save config: " + e.getMessage());
        }
    }

    public static void load(ModuleManager manager) {
        if (!FILE.toFile().exists()) return;
        Properties p = new Properties();
        try (InputStream in = new FileInputStream(FILE.toFile())) {
            p.load(in);
            for (Module m : manager.all()) {
                m.setEnabled(Boolean.parseBoolean(p.getProperty("module." + m.name(), "false")));
            }
        } catch (IOException e) {
            System.err.println("[VapeStyle] Could not load config: " + e.getMessage());
        }
    }
}
