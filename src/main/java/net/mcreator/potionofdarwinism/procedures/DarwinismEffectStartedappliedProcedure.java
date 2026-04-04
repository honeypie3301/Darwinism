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
		if (entity instanceof LivingEntity _livEnt0 && _livEnt0.hasEffect(PotionOfDarwinismModMobEffects.DARWINISM_2) || entity instanceof LivingEntity _livEnt1 && _livEnt1.hasEffect(PotionOfDarwinismModMobEffects.DARWINISM_3)) {
			if (entity instanceof Player _player && !_player.level().isClientSide())
				_player.displayClientMessage(Component.literal("Devolution refused."), true);
			if (entity instanceof LivingEntity _entity)
				_entity.removeEffect(PotionOfDarwinismModMobEffects.DARWINISM);
		}
		PotionOfDarwinismMod.queueServerWork(1, () -> {
			if (entity instanceof LivingEntity _livEnt4 && _livEnt4.hasEffect(PotionOfDarwinismModMobEffects.DARWINISM)) {
				if (entity instanceof LivingEntity _livingEntity5 && _livingEntity5.getAttributes().hasAttribute(Attributes.SAFE_FALL_DISTANCE))
					_livingEntity5.getAttribute(Attributes.SAFE_FALL_DISTANCE).setBaseValue(7);
				if (entity instanceof LivingEntity _livingEntity6 && _livingEntity6.getAttributes().hasAttribute(Attributes.FALL_DAMAGE_MULTIPLIER))
					_livingEntity6.getAttribute(Attributes.FALL_DAMAGE_MULTIPLIER).setBaseValue(0.8);
				if (entity instanceof LivingEntity _livingEntity7 && _livingEntity7.getAttributes().hasAttribute(Attributes.EXPLOSION_KNOCKBACK_RESISTANCE))
					_livingEntity7.getAttribute(Attributes.EXPLOSION_KNOCKBACK_RESISTANCE).setBaseValue(0.9);
				if (entity instanceof LivingEntity _livingEntity8 && _livingEntity8.getAttributes().hasAttribute(Attributes.BURNING_TIME))
					_livingEntity8.getAttribute(Attributes.BURNING_TIME).setBaseValue(0.8);
				if (entity instanceof LivingEntity _livingEntity9 && _livingEntity9.getAttributes().hasAttribute(Attributes.SWEEPING_DAMAGE_RATIO))
					_livingEntity9.getAttribute(Attributes.SWEEPING_DAMAGE_RATIO).setBaseValue(0.5);
				if (entity instanceof LivingEntity _livingEntity10 && _livingEntity10.getAttributes().hasAttribute(Attributes.KNOCKBACK_RESISTANCE))
					_livingEntity10.getAttribute(Attributes.KNOCKBACK_RESISTANCE).setBaseValue(1.2);
				if (entity instanceof LivingEntity _livingEntity11 && _livingEntity11.getAttributes().hasAttribute(Attributes.OXYGEN_BONUS))
					_livingEntity11.getAttribute(Attributes.OXYGEN_BONUS).setBaseValue(8);
				if (entity instanceof LivingEntity _livingEntity12 && _livingEntity12.getAttributes().hasAttribute(Attributes.SUBMERGED_MINING_SPEED))
					_livingEntity12.getAttribute(Attributes.SUBMERGED_MINING_SPEED).setBaseValue(1);
			} else if (entity instanceof LivingEntity _livEnt13 && _livEnt13.hasEffect(PotionOfDarwinismModMobEffects.DARWINISM_2)) {
				if (entity instanceof LivingEntity _livingEntity14 && _livingEntity14.getAttributes().hasAttribute(Attributes.SAFE_FALL_DISTANCE))
					_livingEntity14.getAttribute(Attributes.SAFE_FALL_DISTANCE).setBaseValue(13);
				if (entity instanceof LivingEntity _livingEntity15 && _livingEntity15.getAttributes().hasAttribute(Attributes.FALL_DAMAGE_MULTIPLIER))
					_livingEntity15.getAttribute(Attributes.FALL_DAMAGE_MULTIPLIER).setBaseValue(0.4);
				if (entity instanceof LivingEntity _livingEntity16 && _livingEntity16.getAttributes().hasAttribute(Attributes.EXPLOSION_KNOCKBACK_RESISTANCE))
					_livingEntity16.getAttribute(Attributes.EXPLOSION_KNOCKBACK_RESISTANCE).setBaseValue(0.95);
				if (entity instanceof LivingEntity _livingEntity17 && _livingEntity17.getAttributes().hasAttribute(Attributes.BURNING_TIME))
					_livingEntity17.getAttribute(Attributes.BURNING_TIME).setBaseValue(0.4);
				if (entity instanceof LivingEntity _livingEntity18 && _livingEntity18.getAttributes().hasAttribute(Attributes.SWEEPING_DAMAGE_RATIO))
					_livingEntity18.getAttribute(Attributes.SWEEPING_DAMAGE_RATIO).setBaseValue(0.8);
				if (entity instanceof LivingEntity _livingEntity19 && _livingEntity19.getAttributes().hasAttribute(Attributes.KNOCKBACK_RESISTANCE))
					_livingEntity19.getAttribute(Attributes.KNOCKBACK_RESISTANCE).setBaseValue(1.5);
				if (entity instanceof LivingEntity _livingEntity20 && _livingEntity20.getAttributes().hasAttribute(Attributes.OXYGEN_BONUS))
					_livingEntity20.getAttribute(Attributes.OXYGEN_BONUS).setBaseValue(12);
				if (entity instanceof LivingEntity _livingEntity21 && _livingEntity21.getAttributes().hasAttribute(Attributes.SUBMERGED_MINING_SPEED))
					_livingEntity21.getAttribute(Attributes.SUBMERGED_MINING_SPEED).setBaseValue(1);
				if (entity instanceof LivingEntity _livingEntity22 && _livingEntity22.getAttributes().hasAttribute(Attributes.STEP_HEIGHT))
					_livingEntity22.getAttribute(Attributes.STEP_HEIGHT).setBaseValue(1);
			}
		});
	}
}