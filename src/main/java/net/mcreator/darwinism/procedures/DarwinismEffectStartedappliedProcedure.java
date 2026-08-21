package net.mcreator.darwinism.procedures;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.network.chat.Component;

import net.mcreator.darwinism.init.DarwinismModMobEffects;

public class DarwinismEffectStartedappliedProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (entity instanceof LivingEntity _livEnt0 && _livEnt0.hasEffect(DarwinismModMobEffects.DARWINISM_2) || entity instanceof LivingEntity _livEnt1 && _livEnt1.hasEffect(DarwinismModMobEffects.DARWINISM_3)) {
			if (entity instanceof LivingEntity _entity)
				_entity.removeEffect(DarwinismModMobEffects.DARWINISM);
			if (entity instanceof Player _player && !_player.level().isClientSide())
				_player.displayClientMessage(Component.literal("\u00A79Devolution refused."), true);
		}
	}
}