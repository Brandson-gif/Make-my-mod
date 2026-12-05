package com.ascension.core;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.EnumSet;
import java.util.Set;

/** Tracks which quests are completed and saves them to a small text file. */
public class QuestLog {
    private final Set<Quest> done = EnumSet.noneOf(Quest.class);

    public boolean isDone(Quest q) { return done.contains(q); }

    public int doneCount() { return done.size(); }

    public void setDone(Quest q, boolean value) {
        if (value) done.add(q); else done.remove(q);
    }

    /** Flip a quest and return the new state. */
    public boolean toggle(Quest q) {
        boolean now = !isDone(q);
        setDone(q, now);
        return now;
    }

    public void load(Path file) {
        done.clear();
        if (!Files.exists(file)) return;
        try {
            for (String line : Files.readAllLines(file, StandardCharsets.UTF_8)) {
                String id = line.trim();
                for (Quest q : Quest.values()) {
                    if (q.id.equals(id)) done.add(q);
                }
            }
        } catch (IOException ignored) {
            // A broken file just means a fresh quest log.
        }
    }

    public void save(Path file) {
        try {
            if (file.getParent() != null) Files.createDirectories(file.getParent());
            StringBuilder sb = new StringBuilder();
            for (Quest q : done) sb.append(q.id).append('\n');
            Files.writeString(file, sb.toString(), StandardCharsets.UTF_8);
        } catch (IOException ignored) {
            // Saving is best-effort; never crash the game over it.
        }
    }
}
