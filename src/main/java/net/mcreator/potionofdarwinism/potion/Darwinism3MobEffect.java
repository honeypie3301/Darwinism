package net.mcreator.potionofdarwinism.potion;

import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.resources.ResourceLocation;

import net.mcreator.potionofdarwinism.procedures.RespawnSafetyNet3Procedure;
import net.mcreator.potionofdarwinism.procedures.Darwinism3OnEntityHurtProcedure;
import net.mcreator.potionofdarwinism.procedures.Darwinism3EffectStartedappliedProcedure;
import net.mcreator.potionofdarwinism.procedures.AdaptationLogic3Procedure;
import net.mcreator.potionofdarwinism.PotionOfDarwinismMod;

public class Darwinism3MobEffect extends MobEffect {
	public Darwinism3MobEffect() {
		super(MobEffectCategory.BENEFICIAL, -16765349);
		this.addAttributeModifier(Attributes.MAX_HEALTH, ResourceLocation.fromNamespaceAndPath(PotionOfDarwinismMod.MODID, "effect.darwinism_3_0"), 20, AttributeModifier.Operation.ADD_VALUE);
	}

	@Override
	public void onEffectStarted(LivingEntity entity, int amplifier) {
		Darwinism3EffectStartedappliedProcedure.execute(entity.level(), entity);
	}

	@Override
	public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
		return true;
	}

	@Override
	public boolean applyEffectTick(LivingEntity entity, int amplifier) {
		AdaptationLogic3Procedure.execute(entity.level(), entity.getX(), entity.getY(), entity.getZ(), entity);
		return super.applyEffectTick(entity, amplifier);
	}

	@Override
	public void onMobHurt(LivingEntity entity, int amplifier, DamageSource damagesource, float damage) {
		Darwinism3OnEntityHurtProcedure.execute(damagesource, entity);
	}

	@Override
	public void onMobRemoved(LivingEntity entity, int amplifier, Entity.RemovalReason reason) {
		if (reason == Entity.RemovalReason.KILLED) {
			RespawnSafetyNet3Procedure.execute(entity);
		}
	}
}