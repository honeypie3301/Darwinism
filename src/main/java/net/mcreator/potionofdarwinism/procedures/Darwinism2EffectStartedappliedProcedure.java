package net.mcreator.potionofdarwinism.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.network.chat.Component;

import net.mcreator.potionofdarwinism.init.PotionOfDarwinismModMobEffects;
import net.mcreator.potionofdarwinism.PotionOfDarwinismMod;

public class Darwinism2EffectStartedappliedProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		if (entity instanceof LivingEntity _livEnt0 && _livEnt0.hasEffect(PotionOfDarwinismModMobEffects.DARWINISM_3)) {
			if (entity instanceof LivingEntity _entity)
				_entity.removeEffect(PotionOfDarwinismModMobEffects.DARWINISM_2);
			if (entity instanceof Player _player && !_player.level().isClientSide())
				_player.displayClientMessage(Component.literal("Devolution refused."), true);
		}
		PotionOfDarwinismMod.queueServerWork(50, () -> {
			entity.hurt(new DamageSource(world.holderOrThrow(DamageTypes.MAGIC)), 4);
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(MobEffects.POISON, 120, 0, false, false));
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 220, 0, false, false));
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 40, 1, false, false));
			if (entity instanceof LivingEntity _livEnt8 && _livEnt8.hasEffect(PotionOfDarwinismModMobEffects.DARWINISM_2)) {
				if (entity instanceof LivingEntity _livingEntity9 && _livingEntity9.getAttributes().hasAttribute(Attributes.SAFE_FALL_DISTANCE))
					_livingEntity9.getAttribute(Attributes.SAFE_FALL_DISTANCE).setBaseValue(13);
				if (entity instanceof LivingEntity _livingEntity10 && _livingEntity10.getAttributes().hasAttribute(Attributes.FALL_DAMAGE_MULTIPLIER))
					_livingEntity10.getAttribute(Attributes.FALL_DAMAGE_MULTIPLIER).setBaseValue(0.4);
				if (entity instanceof LivingEntity _livingEntity11 && _livingEntity11.getAttributes().hasAttribute(Attributes.EXPLOSION_KNOCKBACK_RESISTANCE))
					_livingEntity11.getAttribute(Attributes.EXPLOSION_KNOCKBACK_RESISTANCE).setBaseValue(0.95);
				if (entity instanceof LivingEntity _livingEntity12 && _livingEntity12.getAttributes().hasAttribute(Attributes.BURNING_TIME))
					_livingEntity12.getAttribute(Attributes.BURNING_TIME).setBaseValue(0.4);
				if (entity instanceof LivingEntity _livingEntity13 && _livingEntity13.getAttributes().hasAttribute(Attributes.SWEEPING_DAMAGE_RATIO))
					_livingEntity13.getAttribute(Attributes.SWEEPING_DAMAGE_RATIO).setBaseValue(0.8);
				if (entity instanceof LivingEntity _livingEntity14 && _livingEntity14.getAttributes().hasAttribute(Attributes.KNOCKBACK_RESISTANCE))
					_livingEntity14.getAttribute(Attributes.KNOCKBACK_RESISTANCE).setBaseValue(1.5);
				if (entity instanceof LivingEntity _livingEntity15 && _livingEntity15.getAttributes().hasAttribute(Attributes.OXYGEN_BONUS))
					_livingEntity15.getAttribute(Attributes.OXYGEN_BONUS).setBaseValue(12);
				if (entity instanceof LivingEntity _livingEntity16 && _livingEntity16.getAttributes().hasAttribute(Attributes.SUBMERGED_MINING_SPEED))
					_livingEntity16.getAttribute(Attributes.SUBMERGED_MINING_SPEED).setBaseValue(1);
				if (entity instanceof LivingEntity _livingEntity17 && _livingEntity17.getAttributes().hasAttribute(Attributes.STEP_HEIGHT))
					_livingEntity17.getAttribute(Attributes.STEP_HEIGHT).setBaseValue(1);
			}
		});
	}
}