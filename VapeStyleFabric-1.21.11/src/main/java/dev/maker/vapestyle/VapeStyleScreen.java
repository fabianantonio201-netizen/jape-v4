package dev.maker.vapestyle;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import java.util.ArrayList;
import java.util.List;

public final class VapeStyleScreen extends Screen {
    private Category selected = Category.COMBAT;
    private final List<Button> dynamicButtons = new ArrayList<>();
    private int panelX, panelY, panelW = 330, panelH = 250;

    public VapeStyleScreen() {
        super(Component.literal("VapeStyle"));
    }

    @Override
    protected void init() {
        panelX = (width - panelW) / 2;
        panelY = (height - panelH) / 2;
        rebuildButtons();
    }

    private void rebuildButtons() {
        for (Button b : dynamicButtons) removeWidget(b);
        dynamicButtons.clear();

        int x = panelX + 12, y = panelY + 54;
        int index = 0;
        for (Module module : VapeStyleClient.MODULES.in(selected)) {
            final Module target = module;
            Button b = Button.builder(label(target), button -> {
                target.toggle();
                VapeStyleClient.save();
                button.setMessage(label(target));
            }).bounds(x, y + index * 25, 145, 20).build();
            addRenderableWidget(b);
            dynamicButtons.add(b);
            index++;
            if (index >= 7) break;
        }

        int categoryY = panelY + 34;
        int catX = panelX + 10;
        for (Category category : Category.values()) {
            final Category target = category;
            Button b = Button.builder(Component.literal(shortName(category)), button -> {
                selected = target;
                rebuildButtons();
            }).bounds(catX, categoryY, 76, 18).build();
            addRenderableWidget(b);
            dynamicButtons.add(b);
            catX += 78;
            if (catX > panelX + panelW - 75) {
                catX = panelX + 10;
                categoryY += 20;
            }
        }

        Button save = Button.builder(Component.literal("Save profile"), b -> VapeStyleClient.save())
            .bounds(panelX + 170, panelY + 60, 145, 20).build();
        addRenderableWidget(save);
        dynamicButtons.add(save);
        Button close = Button.builder(Component.literal("Close"), b -> onClose())
            .bounds(panelX + 170, panelY + 88, 145, 20).build();
        addRenderableWidget(close);
        dynamicButtons.add(close);
    }

    private Component label(Module m) {
        return Component.literal((m.enabled() ? "[ON] " : "[OFF] ") + m.name());
    }

    private String shortName(Category c) {
        return switch (c) {
            case COMBAT -> "Combat";
            case RENDER -> "Render";
            case UTILITY -> "Utility";
            case NETWORK -> "Network";
            case FAVORITES -> "Favorites";
            case WORLD -> "World";
            case INVENTORY -> "Inventory";
            case PROFILE -> "Profile";
        };
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float delta) {
        renderBackground(graphics, mouseX, mouseY, delta);
        graphics.fill(panelX, panelY, panelX + panelW, panelY + panelH, 0xEE171923);
        graphics.fill(panelX, panelY, panelX + panelW, panelY + 25, 0xFF292D3B);
        graphics.drawString(font, "VapeStyle  |  " + shortName(selected), panelX + 12, panelY + 9, 0xFFFFFFFF);
        graphics.drawString(font, "Right Shift: open/close  |  Click a module to toggle", panelX + 12, panelY + panelH - 18, 0xFFB8C0D4);
        super.render(graphics, mouseX, mouseY, delta);
    }

    @Override
    public void onClose() {
        VapeStyleClient.save();
        super.onClose();
    }

    @Override
    public boolean isPauseScreen() { return false; }
}
