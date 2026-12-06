package com.forjaarcana;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;

/** Poderes pasivos por pieza y bonus de set completo. Se evalúa una vez por segundo. */
public final class ArcanePowers {
    private ArcanePowers() {}

    public static void init() {
        ServerTickEvents.END_SERVER_TICK.register(server -> {
            if (server.getTickCount() % 20 != 0) return;
            for (ServerPlayer player : server.getPlayerList().getPlayers()) {
                boolean helmet = player.getItemBySlot(EquipmentSlot.HEAD).is(ModItems.ARCANE_HELMET);
                boolean chest = player.getItemBySlot(EquipmentSlot.CHEST).is(ModItems.ARCANE_CHESTPLATE);
                boolean legs = player.getItemBySlot(EquipmentSlot.LEGS).is(ModItems.ARCANE_LEGGINGS);
                boolean boots = player.getItemBySlot(EquipmentSlot.FEET).is(ModItems.ARCANE_BOOTS);

                // Poderes por pieza
                if (helmet) apply(player, new MobEffectInstance(MobEffects.NIGHT_VISION, 260, 0, true, false));
                if (legs)   apply(player, new MobEffectInstance(MobEffects.SPEED, 60, 0, true, false));
                if (boots)  apply(player, new MobEffectInstance(MobEffects.JUMP_BOOST, 60, 1, true, false));

                // Bonus de set completo
                if (helmet && chest && legs && boots) {
                    apply(player, new MobEffectInstance(MobEffects.RESISTANCE, 60, 0, true, false));
                    apply(player, new MobEffectInstance(MobEffects.REGENERATION, 60, 0, true, false));
                }
            }
        });
    }

    private static void apply(ServerPlayer player, MobEffectInstance effect) {
        player.addEffect(effect);
    }
}
