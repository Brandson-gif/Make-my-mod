package com.ascension.core;

/** Story quests shown in the Ascension menu. */
public enum Quest {
    OPEN_MENU("open_menu", "Awaken your senses", "Open the Ascension menu with Right Shift."),
    FIRST_TEMPLE("first_temple", "Discover the first divine temple", "Explore the world and find an ancient temple."),
    ANCIENT_GUARDIAN("ancient_guardian", "Defeat the Ancient Guardian", "Defeat the guardian of the temple."),
    CELESTIAL_ARTIFACT("celestial_artifact", "Find a lost celestial artifact", "Search ruins and chests for a divine relic."),
    PROTECT_VILLAGE("protect_village", "Protect a village", "Defend a village from a raid or attack."),
    REACH_HEAVEN("reach_heaven", "Reach Heaven", "Fly above the clouds and enter the divine portal.");

    public final String id;
    public final String title;
    public final String description;

    Quest(String id, String title, String description) {
        this.id = id;
        this.title = title;
        this.description = description;
    }
}
