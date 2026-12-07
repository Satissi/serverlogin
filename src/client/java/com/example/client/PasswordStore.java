package com.example.client;

import com.google.gson.*;
import com.google.gson.reflect.TypeToken;
import net.fabricmc.loader.api.FabricLoader;
import java.nio.file.*;
import java.util.*;

public class PasswordStore {
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("serverlogin.json");
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static Map<String, String> data = new HashMap<>();

    static {
        try {
            if (Files.exists(FILE)) {
                Map<String, String> m = GSON.fromJson(Files.readString(FILE),
                        new TypeToken<Map<String, String>>() {}.getType());
                if (m != null) data = m;
            }
        } catch (Exception e) { e.printStackTrace(); }
    }

    public static String
