package com.zombieclient;

import net.minecraft.client.CloudStatus;
import net.minecraft.client.Minecraft;
import net.minecraft.client.OptionInstance;
import net.minecraft.client.ParticleStatus;
import java.util.HashMap;
import java.util.Map;

/** Applies modules that change vanilla settings, and puts the old value back when turned off. */
final class Toggles {
    private final Map<Module, Object> previous = new HashMap<>();
    private boolean chunks, hitboxes;

    void tick(Minecraft mc) {
        apply(Module.STATIC_FOV, mc.options.fovEffectScale(), 0.0);
        apply(Module.STEADY, mc.options.bobView(), false);
        apply(Module.CLOUDS, mc.options.cloudStatus(), CloudStatus.OFF);
        apply(Module.PARTICLES, mc.options.particles(), ParticleStatus.MINIMAL);
        if (Module.CHUNKS.enabled != chunks) chunks = mc.debugRenderer.switchRenderChunkborder();
        if (Module.HITBOXES.enabled != hitboxes) {
            hitboxes = Module.HITBOXES.enabled;
            mc.getEntityRenderDispatcher().setRenderHitBoxes(hitboxes);
        }
    }

    @SuppressWarnings("unchecked")
    private <T> void apply(Module m, OptionInstance<T> option, T value) {
        if (m.enabled) {
            previous.putIfAbsent(m, option.get());
            option.set(value);
        } else if (previous.containsKey(m)) {
            option.set((T) previous.remove(m));
        }
    }
}
