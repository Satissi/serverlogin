package com.example.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.minecraft.client.multiplayer.ServerData;

public class ExampleModClient implements ClientModInitializer {
    private int delay = -1;
    private String pendingKey, pendingName, pendingPass;

    @Override
    public void onInitializeClient() {
        ClientPlayConnectionEvents.JOIN.register((handler, sender, client) -> {
            ServerData sd = client.getCurrentServer();
            if (sd == null) return;
            pendingKey = PasswordStore.key(client.getUser().getName(), sd.name, sd.ip);
            pendingName = sd.name;
            pendingPass = PasswordStore.get(pendingKey);
            delay = 20;
        });

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (delay > 0) { delay--; return; }
            if (delay == 0) {
                delay = -1;
                if (client.getConnection() == null) return;
                if (pendingPass == null) {
                    client.setScreen(new PasswordScreen(pendingKey, pendingName));
                } else {
                    client.getConnection().sendCommand("login " + pendingPass);
                }
            }
        });
    }
}
