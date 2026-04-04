package net.mcreator.potionofdarwinism.procedures;

import net.minecraftforge.common.ForgeMod;

import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;

import net.mcreator.potionofdarwinism.init.PotionOfDarwinismModMobEffects;

public class Darwinism2EffectExpiresProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (entity instanceof LivingEntity _livEnt0 && _livEnt0.hasEffect(PotionOfDarwinismModMobEffects.DARWINISM_2.get())) {
			if (entity instanceof LivingEntity _livingEntity1 && _livingEntity1.getAttributes().hasAttribute(Attributes.KNOCKBACK_RESISTANCE))
				_livingEntity1.getAttribute(Attributes.KNOCKBACK_RESISTANCE).setBaseValue(0);
			if (entity instanceof LivingEntity _livingEntity2 && _livingEntity2.getAttributes().hasAttribute(Attributes.FLYING_SPEED))
				_livingEntity2.getAttribute(Attributes.FLYING_SPEED).setBaseValue(0.4);
			if (entity instanceof LivingEntity _livingEntity3 && _livingEntity3.getAttributes().hasAttribute(Attributes.MAX_HEALTH))
				_livingEntity3.getAttribute(Attributes.MAX_HEALTH).setBaseValue(20);
			if (entity instanceof LivingEntity _livingEntity4 && _livingEntity4.getAttributes().hasAttribute(ForgeMod.STEP_HEIGHT_ADDITION.get()))
				_livingEntity4.getAttribute(ForgeMod.STEP_HEIGHT_ADDITION.get()).setBaseValue(0.6);
		}
	}
}