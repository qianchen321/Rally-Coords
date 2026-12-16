package dev.chatcoords.rebuilt;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.world.World;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.glfw.GLFW;

public class ChatCoordsClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        var openMenu = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.chat_coords_rebuilt.open_menu", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_G,
                "category.chat_coords_rebuilt"));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openMenu.wasPressed()) {
                if (client.player == null || client.world == null || client.currentScreen != null) {
                    continue;
                }

                Text current = formatCoordinates(client);
                if (Screen.hasShiftDown()) {
                    client.player.networkHandler.sendChatMessage(current.getString());
                } else {
                    Text[] coords = {
                            current,
                            formatNetherCoordinates(client)
                    };
                    client.setScreen(new CoordsScreen(coords));
                }
            }
        });
    }

    private static @NotNull Text formatCoordinates(MinecraftClient client) {
        net.minecraft.util.math.BlockPos blockPos = client.player.getBlockPos();
        int posX = blockPos.getX();
        int posY = blockPos.getY();
        int posZ = blockPos.getZ();
        String dimension = client.world.getRegistryKey().getValue().toString();
        return Text.empty()
                .append(Text.literal(client.player.getName().getString())
                        .formatted(Formatting.AQUA))
                .append(Text.literal(" 位于 ").formatted(Formatting.GRAY))
                .append(Text.literal(posX + " " + posY + " " + posZ)
                        .formatted(Formatting.GREEN))
                .append(Text.literal(" · ").formatted(Formatting.GRAY))
                .append(Text.literal(dimension).formatted(Formatting.DARK_GREEN));
    }

    private static @Nullable Text formatNetherCoordinates(MinecraftClient client) {
        if (client.player == null || client.world == null
                || !World.OVERWORLD.equals(client.world.getRegistryKey())) {
            return null;
        }

        net.minecraft.util.math.BlockPos blockPos = client.player.getBlockPos();
        int netherX = Math.floorDiv(blockPos.getX(), 8);
        int netherZ = Math.floorDiv(blockPos.getZ(), 8);
        return Text.literal("Nether X: " + netherX + " Z: " + netherZ)
                .formatted(Formatting.RED);
    }
}
