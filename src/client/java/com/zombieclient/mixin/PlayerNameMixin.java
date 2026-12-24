package com.zombieclient.mixin;

import com.zombieclient.Badges;
import com.zombieclient.Module;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Player.class)
public class PlayerNameMixin {
    @Inject(method = "getDisplayName", at = @At("RETURN"), cancellable = true)
    private void badge(CallbackInfoReturnable<Component> cir) {
        Player self = (Player) (Object) this;
        if (!Module.BADGES.enabled || !self.level().isClientSide() || !Badges.USERS.contains(self.getUUID())) return;
        Component icon = Component.literal("\uE000").withStyle(Style.EMPTY
                .withColor(0xFFFFFF)
                .withFont(ResourceLocation.fromNamespaceAndPath("zombieclient", "logo")));
        cir.setReturnValue(Component.empty().append(icon).append(" ").append(cir.getReturnValue()));
    }
}
