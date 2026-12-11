package dev.maker.vapestyle;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import org.lwjgl.glfw.GLFW;

public final class VapeStyleClient implements ClientModInitializer {
    public static final ModuleManager MODULES = new ModuleManager();
    private static KeyMapping openGui;

    @Override
    public void onInitializeClient() {
        ConfigStore.load(MODULES);
        openGui = KeyBindingHelper.registerKeyBinding(new KeyMapping(
            "key.vapestyle.open_gui", GLFW.GLFW_KEY_RIGHT_SHIFT,
            KeyMapping.Category.MISC
        ));
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openGui.consumeClick()) {
                client.setScreen(new VapeStyleScreen());
            }
            Module sprint = MODULES.find("Toggle Sprint");
            if (sprint != null && sprint.enabled() && client.player != null) {
                // Convenience toggle: keep sprint active while forward movement is held.
                if (client.player.input.hasForwardImpulse() && !client.player.isCrouching()) {
                    client.player.setSprinting(true);
                }
            }
        });
    }

    public static void save() { ConfigStore.save(MODULES); }
}
