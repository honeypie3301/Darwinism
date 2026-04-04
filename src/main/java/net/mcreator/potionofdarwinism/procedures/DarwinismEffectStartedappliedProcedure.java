package net.mcreator.potionofdarwinism.procedures;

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
		if (entity instanceof LivingEntity _livEnt0 && _livEnt0.hasEffect(PotionOfDarwinismModMobEffects.DARWINISM_2)) {
			if (entity instanceof Player _player && !_player.level().isClientSide())
				_player.displayClientMessage(Component.literal("Devolution refused."), false);
			if (entity instanceof LivingEntity _entity)
				_entity.removeEffect(PotionOfDarwinismModMobEffects.DARWINISM);
		}
		PotionOfDarwinismMod.queueServerWork(1, () -> {
			if (entity instanceof LivingEntity _livEnt3 && _livEnt3.hasEffect(PotionOfDarwinismModMobEffects.DARWINISM)) {
				if (entity instanceof LivingEntity _livingEntity4 && _livingEntity4.getAttributes().hasAttribute(Attributes.SAFE_FALL_DISTANCE))
					_livingEntity4.getAttribute(Attributes.SAFE_FALL_DISTANCE).setBaseValue(7);
				if (entity instanceof LivingEntity _livingEntity5 && _livingEntity5.getAttributes().hasAttribute(Attributes.FALL_DAMAGE_MULTIPLIER))
					_livingEntity5.getAttribute(Attributes.FALL_DAMAGE_MULTIPLIER).setBaseValue(0.8);
				if (entity instanceof LivingEntity _livingEntity6 && _livingEntity6.getAttributes().hasAttribute(Attributes.EXPLOSION_KNOCKBACK_RESISTANCE))
					_livingEntity6.getAttribute(Attributes.EXPLOSION_KNOCKBACK_RESISTANCE).setBaseValue(0.9);
				if (entity instanceof LivingEntity _livingEntity7 && _livingEntity7.getAttributes().hasAttribute(Attributes.BURNING_TIME))
					_livingEntity7.getAttribute(Attributes.BURNING_TIME).setBaseValue(0.8);
				if (entity instanceof LivingEntity _livingEntity8 && _livingEntity8.getAttributes().hasAttribute(Attributes.SWEEPING_DAMAGE_RATIO))
					_livingEntity8.getAttribute(Attributes.SWEEPING_DAMAGE_RATIO).setBaseValue(0.5);
				if (entity instanceof LivingEntity _livingEntity9 && _livingEntity9.getAttributes().hasAttribute(Attributes.KNOCKBACK_RESISTANCE))
					_livingEntity9.getAttribute(Attributes.KNOCKBACK_RESISTANCE).setBaseValue(1.2);
				if (entity instanceof LivingEntity _livingEntity10 && _livingEntity10.getAttributes().hasAttribute(Attributes.OXYGEN_BONUS))
					_livingEntity10.getAttribute(Attributes.OXYGEN_BONUS).setBaseValue(8);
				if (entity instanceof LivingEntity _livingEntity11 && _livingEntity11.getAttributes().hasAttribute(Attributes.SUBMERGED_MINING_SPEED))
					_livingEntity11.getAttribute(Attributes.SUBMERGED_MINING_SPEED).setBaseValue(1);
			} else if (entity instanceof LivingEntity _livEnt12 && _livEnt12.hasEffect(PotionOfDarwinismModMobEffects.DARWINISM_2)) {
				if (entity instanceof LivingEntity _livingEntity13 && _livingEntity13.getAttributes().hasAttribute(Attributes.SAFE_FALL_DISTANCE))
					_livingEntity13.getAttribute(Attributes.SAFE_FALL_DISTANCE).setBaseValue(13);
				if (entity instanceof LivingEntity _livingEntity14 && _livingEntity14.getAttributes().hasAttribute(Attributes.FALL_DAMAGE_MULTIPLIER))
					_livingEntity14.getAttribute(Attributes.FALL_DAMAGE_MULTIPLIER).setBaseValue(0.4);
				if (entity instanceof LivingEntity _livingEntity15 && _livingEntity15.getAttributes().hasAttribute(Attributes.EXPLOSION_KNOCKBACK_RESISTANCE))
					_livingEntity15.getAttribute(Attributes.EXPLOSION_KNOCKBACK_RESISTANCE).setBaseValue(0.95);
				if (entity instanceof LivingEntity _livingEntity16 && _livingEntity16.getAttributes().hasAttribute(Attributes.BURNING_TIME))
					_livingEntity16.getAttribute(Attributes.BURNING_TIME).setBaseValue(0.4);
				if (entity instanceof LivingEntity _livingEntity17 && _livingEntity17.getAttributes().hasAttribute(Attributes.SWEEPING_DAMAGE_RATIO))
					_livingEntity17.getAttribute(Attributes.SWEEPING_DAMAGE_RATIO).setBaseValue(0.8);
				if (entity instanceof LivingEntity _livingEntity18 && _livingEntity18.getAttributes().hasAttribute(Attributes.KNOCKBACK_RESISTANCE))
					_livingEntity18.getAttribute(Attributes.KNOCKBACK_RESISTANCE).setBaseValue(1.5);
				if (entity instanceof LivingEntity _livingEntity19 && _livingEntity19.getAttributes().hasAttribute(Attributes.OXYGEN_BONUS))
					_livingEntity19.getAttribute(Attributes.OXYGEN_BONUS).setBaseValue(12);
				if (entity instanceof LivingEntity _livingEntity20 && _livingEntity20.getAttributes().hasAttribute(Attributes.SUBMERGED_MINING_SPEED))
					_livingEntity20.getAttribute(Attributes.SUBMERGED_MINING_SPEED).setBaseValue(1);
				if (entity instanceof LivingEntity _livingEntity21 && _livingEntity21.getAttributes().hasAttribute(Attributes.STEP_HEIGHT))
					_livingEntity21.getAttribute(Attributes.STEP_HEIGHT).setBaseValue(1);
			}
		});
	}
}