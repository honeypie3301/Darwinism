package net.mcreator.darwinism.potion;

import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.resources.ResourceLocation;

import net.mcreator.darwinism.procedures.DarwinismOnEffectActiveTickProcedure;
import net.mcreator.darwinism.procedures.DarwinismEffectStartedappliedProcedure;
import net.mcreator.darwinism.DarwinismMod;

public class DarwinismMobEffect extends MobEffect {
	public DarwinismMobEffect() {
		super(MobEffectCategory.BENEFICIAL, -16750849);
		this.addAttributeModifier(Attributes.ATTACK_KNOCKBACK, ResourceLocation.fromNamespaceAndPath(DarwinismMod.MODID, "effect.darwinism_0"), 1, AttributeModifier.Operation.ADD_VALUE);
		this.addAttributeModifier(Attributes.ATTACK_DAMAGE, ResourceLocation.fromNamespaceAndPath(DarwinismMod.MODID, "effect.darwinism_1"), 4, AttributeModifier.Operation.ADD_VALUE);
		this.addAttributeModifier(Attributes.BLOCK_BREAK_SPEED, ResourceLocation.fromNamespaceAndPath(DarwinismMod.MODID, "effect.darwinism_2"), 1, AttributeModifier.Operation.ADD_VALUE);
		this.addAttributeModifier(Attributes.BURNING_TIME, ResourceLocation.fromNamespaceAndPath(DarwinismMod.MODID, "effect.darwinism_3"), -2, AttributeModifier.Operation.ADD_VALUE);
		this.addAttributeModifier(Attributes.SAFE_FALL_DISTANCE, ResourceLocation.fromNamespaceAndPath(DarwinismMod.MODID, "effect.darwinism_4"), 1.5, AttributeModifier.Operation.ADD_VALUE);
	}

	@Override
	public void onEffectStarted(LivingEntity entity, int amplifier) {
		DarwinismEffectStartedappliedProcedure.execute(entity);
	}

	@Override
	public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
		return true;
	}

	@Override
	public boolean applyEffectTick(LivingEntity entity, int amplifier) {
		DarwinismOnEffectActiveTickProcedure.execute(entity.level(), entity.getX(), entity.getY(), entity.getZ(), entity);
		return super.applyEffectTick(entity, amplifier);
	}
}