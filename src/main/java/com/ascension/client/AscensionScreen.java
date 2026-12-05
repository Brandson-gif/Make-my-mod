package com.ascension.client;

import com.ascension.core.Quest;
import com.ascension.core.QuestLog;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

/** The Ascension quest menu, opened with Right Shift. */
public class AscensionScreen extends Screen {
    private static final int ROW_HEIGHT = 38;
    private static final int BUTTON_WIDTH = 300;
    private static final int GOLD = 0xFFFFD700;
    private static final int GRAY = 0xFFAAAAAA;
    private static final int WHITE = 0xFFFFFFFF;

    private final QuestLog log;
    private int firstRowY;

    public AscensionScreen(QuestLog log) {
        super(Component.literal("Ascension"));
        this.log = log;
    }

    private static Component label(Quest q, QuestLog log) {
        return Component.literal((log.isDone(q) ? "[x]  " : "[ ]  ") + q.title);
    }

    @Override
    protected void init() {
        int x = this.width / 2 - BUTTON_WIDTH / 2;
        this.firstRowY = 56;
        int y = firstRowY;
        for (Quest q : Quest.values()) {
            Button button = Button.builder(label(q, log), btn -> {
                log.toggle(q);
                AscensionClient.saveQuests();
                btn.setMessage(label(q, log));
            }).bounds(x, y, BUTTON_WIDTH, 20).build();
            this.addRenderableWidget(button);
            y += ROW_HEIGHT;
        }
        this.addRenderableWidget(
            Button.builder(Component.literal("Close"), btn -> this.onClose())
                .bounds(this.width / 2 - 50, y + 4, 100, 20).build()
        );
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float delta) {
        super.extractRenderState(graphics, mouseX, mouseY, delta);

        String title = "ASCENSION";
        graphics.text(this.font, title, this.width / 2 - this.font.width(title) / 2, 14, GOLD, true);

        String sub = "Rank: Mortal   -   Quests " + log.doneCount() + "/" + Quest.values().length;
        graphics.text(this.font, sub, this.width / 2 - this.font.width(sub) / 2, 30, WHITE, true);

        int x = this.width / 2 - BUTTON_WIDTH / 2;
        int y = firstRowY;
        for (Quest q : Quest.values()) {
            graphics.text(this.font, q.description, x + 4, y + 23, GRAY, false);
            y += ROW_HEIGHT;
        }
    }
}
