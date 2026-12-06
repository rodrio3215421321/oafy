package com.forjaarcana;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;

/** Poder activo: clic derecho da Velocidad III y Fuerza II durante 5 s (enfriamiento de 20 s). */
public class ArcaneSwordItem extends Item {
    public ArcaneSwordItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        if (level instanceof ServerLevel) {
            player.addEffect(new MobEffectInstance(MobEffects.SPEED, 100, 2));
            player.addEffect(new MobEffectInstance(MobEffects.STRENGTH, 100, 1));
            player.getCooldowns().addCooldown(player.getItemInHand(hand), 400);
        }
        return InteractionResult.SUCCESS;
    }
}
