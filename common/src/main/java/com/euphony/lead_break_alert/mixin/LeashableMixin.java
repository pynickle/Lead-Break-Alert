package com.euphony.lead_break_alert.mixin;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Leashable;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Leashable.class)
public interface LeashableMixin {
    @Inject(
            method = "tickLeash",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/Leashable;leashTooFarBehaviour()V"
            )
    )
    private static <E extends Entity & Leashable> void onLeashTooFar(ServerLevel level, E entity, CallbackInfo ci) {
        Leashable.LeashData leashData = entity.getLeashData();
        if (leashData != null && leashData.leashHolder instanceof Player player) {
            player.sendOverlayMessage(
                    Component.translatableWithFallback(
                            "message.lead_break_alert.broken_lead.message",
                            "Your lead broke! (%s)",
                            entity.getName().copy().withStyle(ChatFormatting.GOLD)
                    )
            );
        }
    }
}

