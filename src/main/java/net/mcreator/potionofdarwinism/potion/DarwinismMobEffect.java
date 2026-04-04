package net.mcreator.potionofdarwinism.potion;

import net.minecraft.world.entity.ai.attributes.AttributeMap;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffect;

import net.mcreator.potionofdarwinism.procedures.DarwinismEffectStartedappliedProcedure;
import net.mcreator.potionofdarwinism.procedures.DarwinismEffectExpiresProcedure;
import net.mcreator.potionofdarwinism.procedures.AdaptationLogicProcedure;

public class DarwinismMobEffect extends MobEffect {
	public DarwinismMobEffect() {
		super(MobEffectCategory.BENEFICIAL, -16732433);
	}

	@Override
	public void addAttributeModifiers(LivingEntity entity, AttributeMap attributeMap, int amplifier) {
		super.addAttributeModifiers(entity, attributeMap, amplifier);
		DarwinismEffectStartedappliedProcedure.execute(entity.level(), entity);
	}

	@Override
	public void applyEffectTick(LivingEntity entity, int amplifier) {
		AdaptationLogicProcedure.execute(entity.level(), entity.getX(), entity.getY(), entity.getZ(), entity);
	}

	@Override
	public void removeAttributeModifiers(LivingEntity entity, AttributeMap attributeMap, int amplifier) {
		super.removeAttributeModifiers(entity, attributeMap, amplifier);
		DarwinismEffectExpiresProcedure.execute(entity);
	}

	@Override
	public boolean isDurationEffectTick(int duration, int amplifier) {
		return true;
	}
}