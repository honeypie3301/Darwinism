package net.mcreator.darwinism.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.effect.MobEffectInstance;

import net.mcreator.darwinism.init.DarwinismModMobEffects;
import net.mcreator.darwinism.DarwinismMod;

public class Darwinism3EffectStartedappliedProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		if (entity instanceof LivingEntity _livEnt0 && _livEnt0.hasEffect(DarwinismModMobEffects.DARWINISM_3)) {
			if (entity instanceof LivingEntity _entity)
				_entity.removeEffect(DarwinismModMobEffects.DARWINISM_2);
			if (entity instanceof LivingEntity _entity)
				_entity.removeEffect(DarwinismModMobEffects.DARWINISM);
		}
		DarwinismMod.queueServerWork(45, () -> {
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(MobEffects.POISON, 40, 0, false, false));
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 80, 0, false, false));
		});
	}
}