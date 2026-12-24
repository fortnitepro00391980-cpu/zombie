package com.zombieclient;

import net.minecraft.client.Minecraft;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.lwjgl.glfw.GLFW;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayDeque;

public final class Hud {
    private static final ArrayDeque<Long> LEFT = new ArrayDeque<>(), RIGHT = new ArrayDeque<>();
    private static boolean leftWas, rightWas;
    private static int y;

    public static void render(GuiGraphics g) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.options.hideGui || mc.getDebugOverlay().showDebugScreen()) return;
        trackClicks(mc);
        y = Look.HUD_SIDE.index == 1 && Module.KEYSTROKES.enabled ? 98 : 4;

        if (Module.FPS.enabled || Module.FPS_BOOSTER.enabled) {
            // Display only: the multiplier never touches rendering.
            int shown = mc.getFps() * (Module.FPS_BOOSTER.enabled ? 3 : 1);
            line(g, mc, "FPS " + shown);
        }
        if (Module.CPS.enabled) line(g, mc, "CPS " + LEFT.size() + " | " + RIGHT.size());
        if (Module.COORDS.enabled) line(g, mc, String.format("XYZ %d %d %d (%s)", mc.player.getBlockX(),
                mc.player.getBlockY(), mc.player.getBlockZ(), mc.player.getDirection().getName()));
        if (Module.PING.enabled && mc.getConnection() != null) {
            PlayerInfo info = mc.getConnection().getPlayerInfo(mc.player.getUUID());
            if (info != null) line(g, mc, "Ping " + info.getLatency() + " ms");
        }
        if (Module.CLOCK.enabled) line(g, mc, LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm")));
        var player = mc.player;
        if (Module.DIRECTION.enabled) line(g, mc, "Facing " + player.getDirection().getName());
        if (Module.MEMORY.enabled) {
            Runtime r = Runtime.getRuntime();
            line(g, mc, "Memory " + (r.totalMemory() - r.freeMemory()) / 1048576 + " MB");
        }
        if (Module.BIOME.enabled) line(g, mc, "Biome " + mc.level.getBiome(player.blockPosition())
                .unwrapKey().map(k -> k.location().getPath()).orElse("unknown"));
        if (Module.SPEED.enabled) line(g, mc, String.format("%.1f blocks/s",
                Math.hypot(player.getX() - player.xo, player.getZ() - player.zo) * 20));
        if (Module.WORLD_CLOCK.enabled) {
            long t = (mc.level.getDayTime() + 6000) % 24000;
            line(g, mc, String.format("World %02d:%02d", t / 1000, t % 1000 * 60 / 1000));
        }
        if (Module.SERVER.enabled) line(g, mc,
                mc.getCurrentServer() == null ? "Singleplayer" : mc.getCurrentServer().ip);
        if (Module.ITEMS.enabled && !player.getMainHandItem().isEmpty())
            line(g, mc, "Held x" + player.getInventory().countItem(player.getMainHandItem().getItem()));
        if (Module.POTS.enabled) line(g, mc, "Pots " + player.getInventory().items.stream()
                .filter(s -> s.is(Items.POTION) || s.is(Items.SPLASH_POTION)).count());
        if (Module.EFFECTS.enabled) {
            for (var e : player.getActiveEffects()) {
                if (!e.showIcon()) continue;
                line(g, mc, e.getEffect().value().getDisplayName().getString() + " "
                        + (e.isInfiniteDuration() ? "" : e.getDuration() / 20 + "s"));
            }
        }
        if (Module.INVENTORY.enabled) {
            int top = g.guiHeight() - 60;
            g.fill(2, top - 2, 166, top + 54, background());
            for (int i = 0; i < 27; i++) {
                ItemStack stack = player.getInventory().items.get(i + 9);
                int x = 4 + i % 9 * 18, sy = top + i / 9 * 18;
                g.renderItem(stack, x, sy);
                g.renderItemDecorations(mc.font, stack, x, sy);
            }
        }
        if (Module.ARMOR.enabled) {
            for (int i = 3; i >= 0; i--) item(g, mc, mc.player.getInventory().armor.get(i));
            item(g, mc, mc.player.getMainHandItem());
        }
        if (Module.KEYSTROKES.enabled) keystrokes(g, mc);
    }

    private static void line(GuiGraphics g, Minecraft mc, String text) {
        int w = mc.font.width(Bubble.of(text)) + 8;
        int x = Look.HUD_SIDE.index == 0 ? 4 : g.guiWidth() - w - 4;
        if (Look.HUD_BG.index != 2) g.fill(x, y, x + w, y + 13, background());
        g.drawString(mc.font, Bubble.of(text), x + 4, y + 3,
                Look.HUD_TEXT.index == 1 ? Look.accent() : 0xFFFFFFFF, false);
        y += 15;
    }

    private static int background() {
        return switch (Look.HUD_BG.index) {
            case 1 -> 0x50101A14;
            case 2 -> 0;
            default -> 0xB00B140F;
        };
    }

    private static void item(GuiGraphics g, Minecraft mc, ItemStack stack) {
        if (stack.isEmpty()) return;
        int x = Look.HUD_SIDE.index == 0 ? 4 : g.guiWidth() - 20;
        g.renderItem(stack, x, y);
        g.renderItemDecorations(mc.font, stack, x, y);
        y += 18;
    }

    private static void trackClicks(Minecraft mc) {
        long window = mc.getWindow().getWindow(), now = System.currentTimeMillis();
        boolean l = mc.screen == null && GLFW.glfwGetMouseButton(window, 0) == GLFW.GLFW_PRESS;
        boolean r = mc.screen == null && GLFW.glfwGetMouseButton(window, 1) == GLFW.GLFW_PRESS;
        if (l && !leftWas) LEFT.add(now);
        if (r && !rightWas) RIGHT.add(now);
        leftWas = l;
        rightWas = r;
        while (!LEFT.isEmpty() && now - LEFT.peek() > 1000) LEFT.poll();
        while (!RIGHT.isEmpty() && now - RIGHT.peek() > 1000) RIGHT.poll();
    }

    private static void keystrokes(GuiGraphics g, Minecraft mc) {
        int x = g.guiWidth() - 68, top = 6;
        key(g, mc, mc.options.keyUp, "W", x + 22, top, 20);
        key(g, mc, mc.options.keyLeft, "A", x, top + 22, 20);
        key(g, mc, mc.options.keyDown, "S", x + 22, top + 22, 20);
        key(g, mc, mc.options.keyRight, "D", x + 44, top + 22, 20);
        key(g, mc, mc.options.keyAttack, "LMB", x, top + 44, 31);
        key(g, mc, mc.options.keyUse, "RMB", x + 33, top + 44, 31);
        key(g, mc, mc.options.keyJump, "SPACE", x, top + 66, 64);
    }

    private static void key(GuiGraphics g, Minecraft mc, KeyMapping k, String label, int x, int y, int w) {
        g.fill(x, y, x + w, y + 20, k.isDown() ? Look.accent() : background());
        g.drawCenteredString(mc.font, Bubble.of(label), x + w / 2, y + 6, 0xFFFFFFFF);
    }
}
