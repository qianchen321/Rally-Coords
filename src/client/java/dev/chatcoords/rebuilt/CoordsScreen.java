package dev.chatcoords.rebuilt;

import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
import org.jetbrains.annotations.Nullable;
import net.minecraft.client.gui.widget.DirectionalLayoutWidget;
import net.minecraft.client.gui.widget.SimplePositioningWidget;

public class CoordsScreen extends Screen {
    private final Text currentCoords;
    private final @Nullable Text netherCoords;

    public CoordsScreen(Text[] coords) {
        super(Text.literal("坐标菜单"));
        this.currentCoords = coords[0];
        this.netherCoords = coords[1];
    }

    @Override
    protected void init() {
        int buttonWidth = Math.max(1, Math.min(160, width - 16));

        var buttonCurrentPos = ButtonWidget.builder(Text.literal("当前位置"), b -> {
            if (client != null && client.player != null) {
                if (Screen.hasShiftDown()) {
                    client.player.networkHandler.sendChatMessage(currentCoords.getString());
                } else {
                    client.player.sendMessage(currentCoords, false);
                }
            }
            close();
        }).size(buttonWidth, 20).build();

        Text netherLabel = Text.literal(netherCoords == null ? "下界换算（仅主世界）" : "换算下界坐标");
        var buttonNetherPos = ButtonWidget.builder(netherLabel, b -> {
            if (netherCoords == null) return;
            if (client != null && client.player != null) {
                if (Screen.hasShiftDown()) {
                    client.player.networkHandler.sendChatMessage(netherCoords.getString());
                } else {
                    client.player.sendMessage(netherCoords, false);
                }
            }
            close();
        }).size(buttonWidth, 20).build();

        buttonNetherPos.active = netherCoords != null;

        int gap = 8;
        var layout = width >= 2 * buttonWidth + gap + 16
                ? DirectionalLayoutWidget.horizontal()
                : DirectionalLayoutWidget.vertical();

        layout.spacing(gap);
        layout.add(buttonCurrentPos);
        layout.add(buttonNetherPos);
        layout.refreshPositions();
        SimplePositioningWidget.setPos(layout, 0, 0, width, height);
        layout.forEachChild(this::addDrawableChild);
    }
}