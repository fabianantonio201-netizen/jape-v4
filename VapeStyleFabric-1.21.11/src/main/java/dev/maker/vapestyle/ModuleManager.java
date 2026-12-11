package dev.maker.vapestyle;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class ModuleManager {
    private final List<Module> modules = new ArrayList<>();

    public ModuleManager() {
        add("CPS Counter", Category.COMBAT);
        add("Click Display", Category.COMBAT);
        add("FPS Display", Category.RENDER);
        add("Coordinates", Category.RENDER);
        add("Clock", Category.RENDER);
        add("Toggle Sprint", Category.UTILITY);
        add("Session Timer", Category.UTILITY);
        add("Ping Display", Category.NETWORK);
        add("Connection Status", Category.NETWORK);
        add("Favorite Marker", Category.FAVORITES);
        add("Biome Display", Category.WORLD);
        add("World Time", Category.WORLD);
        add("Inventory Count", Category.INVENTORY);
        add("Durability Reminder", Category.INVENTORY);
        add("Profile Manager", Category.PROFILE);
    }

    private void add(String name, Category category) {
        modules.add(new Module(name, category, false));
    }

    public List<Module> all() { return Collections.unmodifiableList(modules); }

    public List<Module> in(Category category) {
        return modules.stream().filter(m -> m.category() == category).toList();
    }

    public Module find(String name) {
        return modules.stream().filter(m -> m.name().equals(name)).findFirst().orElse(null);
    }
}
