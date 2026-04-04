package net.mcreator.potionofdarwinism.procedures;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;

import net.mcreator.potionofdarwinism.init.PotionOfDarwinismModMobEffects;

public class Darwinism2EffectExpiresProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (!(entity instanceof LivingEntity _livEnt0 && _livEnt0.hasEffect(PotionOfDarwinismModMobEffects.DARWINISM_3))) {
			AttributeResetProcedure.execute(entity);
		}
	}
}