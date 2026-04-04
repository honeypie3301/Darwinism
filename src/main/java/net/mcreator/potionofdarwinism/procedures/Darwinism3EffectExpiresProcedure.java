package net.mcreator.potionofdarwinism.procedures;

import net.minecraft.world.entity.Entity;

public class Darwinism3EffectExpiresProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (entity != null) {
			AttributeResetProcedure.execute(entity);
		}
	}
}