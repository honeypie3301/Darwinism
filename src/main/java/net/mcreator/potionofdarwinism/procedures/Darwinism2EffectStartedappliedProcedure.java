package net.mcreator.potionofdarwinism.procedures;

import net.minecraftforge.common.ForgeMod;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.core.registries.Registries;

import net.mcreator.potionofdarwinism.init.PotionOfDarwinismModMobEffects;
import net.mcreator.potionofdarwinism.PotionOfDarwinismMod;

public class Darwinism2EffectStartedappliedProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		if (entity instanceof LivingEntity _livEnt0 && _livEnt0.hasEffect(PotionOfDarwinismModMobEffects.DARWINISM_2.get())) {
			if (entity instanceof LivingEntity _entity)
				_entity.removeEffect(PotionOfDarwinismModMobEffects.DARWINISM.get());
		}
		PotionOfDarwinismMod.queueServerWork(50, () -> {
			entity.hurt(new DamageSource(world.registryAccess().registryOrThrow(Registries.DAMAGE_TYPE).getHolderOrThrow(DamageTypes.MAGIC)), 6);
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(MobEffects.POISON, 120, 0, false, false));
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 220, 0, false, false));
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 40, 1, false, false));
			if (entity instanceof LivingEntity _livEnt7 && _livEnt7.hasEffect(PotionOfDarwinismModMobEffects.DARWINISM_2.get())) {
				if (entity instanceof LivingEntity _livingEntity8 && _livingEntity8.getAttributes().hasAttribute(Attributes.KNOCKBACK_RESISTANCE))
					_livingEntity8.getAttribute(Attributes.KNOCKBACK_RESISTANCE).setBaseValue(1.5);
				if (entity instanceof LivingEntity _livingEntity9 && _livingEntity9.getAttributes().hasAttribute(Attributes.MAX_HEALTH))
					_livingEntity9.getAttribute(Attributes.MAX_HEALTH).setBaseValue(30);
				if (entity instanceof LivingEntity _livingEntity10 && _livingEntity10.getAttributes().hasAttribute(ForgeMod.STEP_HEIGHT_ADDITION.get()))
					_livingEntity10.getAttribute(ForgeMod.STEP_HEIGHT_ADDITION.get()).setBaseValue(1);
				if (entity instanceof LivingEntity _livingEntity11 && _livingEntity11.getAttributes().hasAttribute(Attributes.FLYING_SPEED))
					_livingEntity11.getAttribute(Attributes.FLYING_SPEED).setBaseValue(0.6);
			}
		});
	}
}