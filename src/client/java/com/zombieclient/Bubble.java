package com.zombieclient;

import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.resources.ResourceLocation;

public final class Bubble {
    private static final Style STYLE = Style.EMPTY.withFont(
            ResourceLocation.fromNamespaceAndPath("zombieclient", "bubble"));

    public static Component of(String text) {
        return Look.FONT.index == 0 ? Component.literal(text).withStyle(STYLE) : Component.literal(text);
    }
}
