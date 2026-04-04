package net.mcreator.potionofdarwinism.potion;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.damagesource.DamageSource;

import net.mcreator.potionofdarwinism.procedures.RespawnSafetyNet2Procedure;
import net.mcreator.potionofdarwinism.procedures.DarwinismOnEntityHurtProcedure;
import net.mcreator.potionofdarwinism.procedures.Darwinism2EffectStartedappliedProcedure;
import net.mcreator.potionofdarwinism.procedures.AdaptationLogic2Procedure;

public class Darwinism2MobEffect extends MobEffect {
	public Darwinism2MobEffect() {
		super(MobEffectCategory.BENEFICIAL, -16759931);
	}

	@Override
	public void onEffectStarted(LivingEntity entity, int amplifier) {
		Darwinism2EffectStartedappliedProcedure.execute(entity.level(), entity);
	}

	@Override
	public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
		return true;
	}

	@Override
	public boolean applyEffectTick(LivingEntity entity, int amplifier) {
		AdaptationLogic2Procedure.execute(entity.level(), entity.getX(), entity.getY(), entity.getZ(), entity);
		return super.applyEffectTick(entity, amplifier);
	}

	@Override
	public void onMobHurt(LivingEntity entity, int amplifier, DamageSource damagesource, float damage) {
		DarwinismOnEntityHurtProcedure.execute(damagesource, entity);
	}

	@Override
	public void onMobRemoved(LivingEntity entity, int amplifier, Entity.RemovalReason reason) {
		if (reason == Entity.RemovalReason.KILLED) {
			RespawnSafetyNet2Procedure.execute(entity);
		}
	}
}