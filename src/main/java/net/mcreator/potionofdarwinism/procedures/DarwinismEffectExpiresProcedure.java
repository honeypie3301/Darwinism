package net.mcreator.potionofdarwinism.procedures;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;

import net.mcreator.potionofdarwinism.init.PotionOfDarwinismModMobEffects;

public class DarwinismEffectExpiresProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (!(entity instanceof LivingEntity _livEnt0 && _livEnt0.hasEffect(PotionOfDarwinismModMobEffects.DARWINISM_2)) && !(entity instanceof LivingEntity _livEnt1 && _livEnt1.hasEffect(PotionOfDarwinismModMobEffects.DARWINISM_3))) {
			AttributeResetProcedure.execute(entity);
		}
	}
}