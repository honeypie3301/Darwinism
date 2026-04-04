package net.mcreator.potionofdarwinism.procedures;

import net.minecraftforge.common.ForgeMod;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.network.chat.Component;

import net.mcreator.potionofdarwinism.init.PotionOfDarwinismModMobEffects;
import net.mcreator.potionofdarwinism.PotionOfDarwinismMod;

public class DarwinismEffectStartedappliedProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		if (entity instanceof LivingEntity _livEnt0 && _livEnt0.hasEffect(PotionOfDarwinismModMobEffects.DARWINISM_2.get())) {
			if (entity instanceof Player _player && !_player.level().isClientSide())
				_player.displayClientMessage(Component.literal("Devolution refused."), false);
			if (entity instanceof LivingEntity _entity)
				_entity.removeEffect(PotionOfDarwinismModMobEffects.DARWINISM.get());
		}
		PotionOfDarwinismMod.queueServerWork(1, () -> {
			if (entity instanceof LivingEntity _livEnt3 && _livEnt3.hasEffect(PotionOfDarwinismModMobEffects.DARWINISM.get())) {
				if (entity instanceof LivingEntity _livingEntity4 && _livingEntity4.getAttributes().hasAttribute(Attributes.KNOCKBACK_RESISTANCE))
					_livingEntity4.getAttribute(Attributes.KNOCKBACK_RESISTANCE).setBaseValue(0.5);
				if (entity instanceof LivingEntity _livingEntity5 && _livingEntity5.getAttributes().hasAttribute(Attributes.MAX_HEALTH))
					_livingEntity5.getAttribute(Attributes.MAX_HEALTH).setBaseValue(24);
				if (entity instanceof LivingEntity _livingEntity6 && _livingEntity6.getAttributes().hasAttribute(Attributes.FLYING_SPEED))
					_livingEntity6.getAttribute(Attributes.FLYING_SPEED).setBaseValue(0.45);
			} else if (entity instanceof LivingEntity _livEnt7 && _livEnt7.hasEffect(PotionOfDarwinismModMobEffects.DARWINISM_2.get())) {
				if (entity instanceof LivingEntity _livingEntity8 && _livingEntity8.getAttributes().hasAttribute(Attributes.KNOCKBACK_RESISTANCE))
					_livingEntity8.getAttribute(Attributes.KNOCKBACK_RESISTANCE).setBaseValue(1.5);
				if (entity instanceof LivingEntity _livingEntity9 && _livingEntity9.getAttributes().hasAttribute(Attributes.MAX_HEALTH))
					_livingEntity9.getAttribute(Attributes.MAX_HEALTH).setBaseValue(30);
				if (entity instanceof LivingEntity _livingEntity10 && _livingEntity10.getAttributes().hasAttribute(Attributes.FLYING_SPEED))
					_livingEntity10.getAttribute(Attributes.FLYING_SPEED).setBaseValue(0.6);
				if (entity instanceof LivingEntity _livingEntity11 && _livingEntity11.getAttributes().hasAttribute(ForgeMod.STEP_HEIGHT_ADDITION.get()))
					_livingEntity11.getAttribute(ForgeMod.STEP_HEIGHT_ADDITION.get()).setBaseValue(1);
			}
		});
	}
}