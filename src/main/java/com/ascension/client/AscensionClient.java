package com.ascension.client;

import com.ascension.Ascension;
import com.ascension.core.Quest;
import com.ascension.core.QuestLog;
import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;

import java.nio.file.Path;

public class AscensionClient implements ClientModInitializer {
    private static final QuestLog QUESTS = new QuestLog();
    private static Path questFile;

    private static KeyMapping openMenuKey;

    public static void saveQuests() {
        if (questFile != null) QUESTS.save(questFile);
    }

    @Override
    public void onInitializeClient() {
        questFile = FabricLoader.getInstance().getConfigDir().resolve("ascension-quests.txt");
        QUESTS.load(questFile);

        KeyMapping.Category category = KeyMapping.Category.register(
            Identifier.fromNamespaceAndPath(Ascension.MOD_ID, "main")
        );

        openMenuKey = KeyMappingHelper.registerKeyMapping(new KeyMapping(
            "key.ascension.open_menu",
            InputConstants.Type.KEYSYM,
            InputConstants.KEY_RSHIFT,
            category
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openMenuKey.consumeClick()) {
                if (client.player == null) continue;
                QUESTS.setDone(Quest.OPEN_MENU, true);
                saveQuests();
                client.gui.setScreen(new AscensionScreen(QUESTS));
            }
        });
    }
}
