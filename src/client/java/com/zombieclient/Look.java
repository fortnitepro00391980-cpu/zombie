package com.zombieclient;

/** Customization options. Clicking a row in the Customize tab cycles its choice. */
public enum Look {
    ACCENT("Accent color", "Green", "Lime", "Mint", "Emerald", "Cyan", "Purple", "Red"),
    PANEL("Menu shade", "Dark green", "Black", "See-through"),
    HUD_BG("HUD background", "Dark", "Light", "Off"),
    HUD_TEXT("HUD text color", "White", "Accent"),
    HUD_SIDE("HUD info side", "Left", "Right"),
    FONT("Font", "Bubble", "Minecraft");

    private static final int[] ACCENTS = {0xFF4ADE80, 0xFFA3E635, 0xFF6EE7B7, 0xFF10B981,
            0xFF22D3EE, 0xFFC084FC, 0xFFF87171};

    public final String title;
    public final String[] choices;
    public int index;

    Look(String title, String... choices) {
        this.title = title;
        this.choices = choices;
    }

    public String value() {
        return choices[index];
    }

    // A darker version of the accent, used for the client name.
    public static int title() {
        int c = accent();
        int r = (c >> 16 & 255) * 6 / 10, g = (c >> 8 & 255) * 6 / 10, b = (c & 255) * 6 / 10;
        return 0xFF000000 | r << 16 | g << 8 | b;
    }

    public static int accent() {
        return ACCENTS[ACCENT.index];
    }
}
