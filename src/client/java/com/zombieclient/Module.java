package com.zombieclient;

public enum Module {
    FPS("FPS Counter", "Shows your frames per second", "HUD", true),
    CPS("CPS Counter", "Shows left and right clicks per second", "HUD", false),
    KEYSTROKES("Keystrokes", "Shows WASD, space and mouse buttons", "HUD", false),
    COORDS("Coordinates", "Shows your position and facing direction", "HUD", true),
    PING("Ping", "Shows your server latency", "HUD", false),
    CLOCK("Clock", "Shows your real-world time", "HUD", false),
    ARMOR("Armor Status", "Shows armor and held item durability", "HUD", false),
    SPRINT("Toggle Sprint", "Keeps sprint held for you", "PvP", false),
    ZOOM("Zoom", "Hold C to zoom in", "Visual", true),
    FULLBRIGHT("Fullbright", "Night vision on your screen (check server rules)", "Visual", false),
    DIRECTION("Direction", "Shows which way you face", "HUD", false),
    MEMORY("Memory", "Shows memory in use", "HUD", false),
    BIOME("Biome", "Shows your current biome", "HUD", false),
    SPEED("Speed", "Shows blocks per second", "HUD", false),
    WORLD_CLOCK("World Clock", "Shows in-game time", "HUD", false),
    SERVER("Server Info", "Shows the server address", "HUD", false),
    ITEMS("Item Counter", "Counts your held item", "HUD", false),
    POTS("Pot Counter", "Counts potions in your inventory", "HUD", false),
    EFFECTS("Potion Status", "Lists effects and time left", "HUD", false),
    INVENTORY("Inventory", "Shows your inventory on screen", "HUD", false),
    SNEAK("Toggle Sneak", "Keeps sneak held for you", "PvP", false),
    HITBOXES("Hitboxes", "Draws entity hitboxes (check server rules)", "PvP", false),
    STATIC_FOV("Static FOV", "Stops FOV changing with speed", "Visual", false),
    STEADY("Steady Camera", "Turns off view bobbing", "Visual", false),
    CHUNKS("Chunk Borders", "Shows chunk edges", "Visual", false),
    CLOUDS("Hide Clouds", "Turns clouds off", "Visual", false),
    PARTICLES("Particle Limiter", "Minimal particles", "Performance", false),
    TITLE("Zombie Title Screen", "Logo on the main menu", "Social", true),
    BADGES("Zombie Badges", "Logo by names of other users", "Social", true),
    FPS_BOOSTER("FPS Booster (display only)", "Shows 3x your FPS. Does NOT change performance", "Settings", false);

    public final String title, description, category;
    public boolean enabled;
    public int key = -1;

    Module(String title, String description, String category, boolean enabled) {
        this.title = title;
        this.description = description;
        this.category = category;
        this.enabled = enabled;
    }
}
