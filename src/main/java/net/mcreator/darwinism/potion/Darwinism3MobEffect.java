package net.mcreator.darwinism.potion;

import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.resources.ResourceLocation;

import net.mcreator.darwinism.procedures.Darwinism3OnEffectActiveTickProcedure;
import net.mcreator.darwinism.procedures.Darwinism3EffectStartedappliedProcedure;
import net.mcreator.darwinism.DarwinismMod;

public class Darwinism3MobEffect extends MobEffect {
	public Darwinism3MobEffect() {
		super(MobEffectCategory.BENEFICIAL, -16750849);
		this.addAttributeModifier(Attributes.ATTACK_KNOCKBACK, ResourceLocation.fromNamespaceAndPath(DarwinismMod.MODID, "effect.darwinism_3_0"), 1, AttributeModifier.Operation.ADD_VALUE);
		this.addAttributeModifier(Attributes.ATTACK_DAMAGE, ResourceLocation.fromNamespaceAndPath(DarwinismMod.MODID, "effect.darwinism_3_1"), 4, AttributeModifier.Operation.ADD_VALUE);
		this.addAttributeModifier(Attributes.BLOCK_BREAK_SPEED, ResourceLocation.fromNamespaceAndPath(DarwinismMod.MODID, "effect.darwinism_3_2"), 1, AttributeModifier.Operation.ADD_VALUE);
		this.addAttributeModifier(Attributes.BURNING_TIME, ResourceLocation.fromNamespaceAndPath(DarwinismMod.MODID, "effect.darwinism_3_3"), -2, AttributeModifier.Operation.ADD_VALUE);
		this.addAttributeModifier(Attributes.SAFE_FALL_DISTANCE, ResourceLocation.fromNamespaceAndPath(DarwinismMod.MODID, "effect.darwinism_3_4"), 1.5, AttributeModifier.Operation.ADD_VALUE);
		this.addAttributeModifier(Attributes.EXPLOSION_KNOCKBACK_RESISTANCE, ResourceLocation.fromNamespaceAndPath(DarwinismMod.MODID, "effect.darwinism_3_5"), 0.3, AttributeModifier.Operation.ADD_VALUE);
		this.addAttributeModifier(Attributes.MAX_HEALTH, ResourceLocation.fromNamespaceAndPath(DarwinismMod.MODID, "effect.darwinism_3_6"), 8, AttributeModifier.Operation.ADD_VALUE);
		this.addAttributeModifier(Attributes.OXYGEN_BONUS, ResourceLocation.fromNamespaceAndPath(DarwinismMod.MODID, "effect.darwinism_3_7"), 0.5, AttributeModifier.Operation.ADD_VALUE);
		this.addAttributeModifier(Attributes.SUBMERGED_MINING_SPEED, ResourceLocation.fromNamespaceAndPath(DarwinismMod.MODID, "effect.darwinism_3_8"), 0.6, AttributeModifier.Operation.ADD_VALUE);
		this.addAttributeModifier(Attributes.KNOCKBACK_RESISTANCE, ResourceLocation.fromNamespaceAndPath(DarwinismMod.MODID, "effect.darwinism_3_9"), 0.2, AttributeModifier.Operation.ADD_VALUE);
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
		Darwinism3OnEffectActiveTickProcedure.execute(entity.level(), entity.getX(), entity.getY(), entity.getZ(), entity);
		return super.applyEffectTick(entity, amplifier);
	}
}