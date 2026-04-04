package net.mcreator.potionofdarwinism.potion;

import net.minecraft.world.entity.ai.attributes.AttributeMap;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffect;

import net.mcreator.potionofdarwinism.procedures.Darwinism2EffectStartedappliedProcedure;
import net.mcreator.potionofdarwinism.procedures.Darwinism2EffectExpiresProcedure;
import net.mcreator.potionofdarwinism.procedures.AdaptationLogic2Procedure;

public class Darwinism2MobEffect extends MobEffect {
	public Darwinism2MobEffect() {
		super(MobEffectCategory.BENEFICIAL, -16759931);
	}

	@Override
	public void addAttributeModifiers(LivingEntity entity, AttributeMap attributeMap, int amplifier) {
		super.addAttributeModifiers(entity, attributeMap, amplifier);
		Darwinism2EffectStartedappliedProcedure.execute(entity.level(), entity);
	}

	@Override
	public void applyEffectTick(LivingEntity entity, int amplifier) {
		AdaptationLogic2Procedure.execute(entity.level(), entity.getX(), entity.getY(), entity.getZ(), entity);
	}

	@Override
	public void removeAttributeModifiers(LivingEntity entity, AttributeMap attributeMap, int amplifier) {
		super.removeAttributeModifiers(entity, attributeMap, amplifier);
		Darwinism2EffectExpiresProcedure.execute(entity);
	}

	@Override
	public boolean isDurationEffectTick(int duration, int amplifier) {
		return true;
	}
}