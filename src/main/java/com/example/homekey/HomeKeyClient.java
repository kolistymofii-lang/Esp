package com.example.homekey;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;

public class HomeKeyClient implements ClientModInitializer {
    private static KeyBinding homeKey;

    @Override
    public void onInitializeClient() {
        KeyBinding.Category category =
            KeyBinding.Category.create(Identifier.of("homekey", "main"));

        homeKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "key.homekey.home",
            InputUtil.Type.KEYSYM,
            GLFW.GLFW_KEY_Y,
            category
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (homeKey.wasPressed()) {
                if (client.player != null) {
                    client.player.networkHandler.sendChatCommand("home");
                }
            }
        });
    }
}
