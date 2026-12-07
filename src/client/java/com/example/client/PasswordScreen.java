package com.example.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.StringWidget;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.client.gui.screens.multiplayer.JoinMultiplayerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.util.FormattedCharSequence;

public class PasswordScreen extends Screen {
    private final String key, serverName;
    private EditBox box;

    public PasswordScreen(String key, String serverName) {
        super(Component.literal("Sunucu Sifresi"));
        this.key = key;
        this.serverName = serverName;
    }

    @Override
    protected void init() {
        int cx = this.width / 2, cy = this.height / 2;

        StringWidget title = new StringWidget(cx - 150, cy - 40, 300, 12,
                Component.literal("\"" + serverName + "\" sunucusundaki sifren ne?"), this.font);
        title.alignCenter();
        addRenderableWidget(title);

        box = new EditBox(this.font, cx - 100, cy - 15, 200, 20, Component.literal("Sifre"));
        box.setMaxLength(128);
        box.addFormatter((s, i) -> FormattedCharSequence.forward("*".repeat(s.length()), Style.EMPTY));
        addRenderableWidget(box);
        setInitialFocus(box);

        addRenderableWidget(Button.builder(Component.literal("Tamam"), b -> save())
                .bounds(cx - 100, cy + 15, 200, 20).build());

        addRenderableWidget(Button.builder(Component.literal("< Geri"), b -> back())
                .bounds(6, 6, 60, 20).build());
    }

    private void save() {
        String pass = box.getValue();
        if (pass.isEmpty()) return;
        PasswordStore.put(key, pass);
        Minecraft mc = Minecraft.getInstance();
        if (mc.getConnection() != null) mc.getConnection().sendCommand("login " + pass);
        mc.setScreen(null);
    }

    private void back() {
        Minecraft mc = Minecraft.getInstance();
        mc.disconnect(new JoinMultiplayerScreen(new TitleScreen()), false);
    }
}
