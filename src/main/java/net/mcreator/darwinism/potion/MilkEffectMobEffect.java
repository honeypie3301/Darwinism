package net.mcreator.darwinism.potion;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffect;

import net.mcreator.darwinism.procedures.MilkEffectEffectStartedappliedProcedure;

public class MilkEffectMobEffect extends MobEffect {
	public MilkEffectMobEffect() {
		super(MobEffectCategory.NEUTRAL, -1710619);
	}

	@Override
	public void onEffectStarted(LivingEntity entity, int amplifier) {
		MilkEffectEffectStartedappliedProcedure.execute(entity);
	}
}