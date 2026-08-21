package net.mcreator.darwinism.procedures;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;

import net.mcreator.darwinism.network.DarwinismModVariables;
import net.mcreator.darwinism.init.DarwinismModMobEffects;

public class MilkEffectEffectStartedappliedProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (entity.getData(DarwinismModVariables.PLAYER_VARIABLES).isDarwinismPermanent == true) {
			{
				DarwinismModVariables.PlayerVariables _vars = entity.getData(DarwinismModVariables.PLAYER_VARIABLES);
				_vars.milkDrunkCount = entity.getData(DarwinismModVariables.PLAYER_VARIABLES).milkDrunkCount + 1;
				_vars.markSyncDirty();
			}
			if (entity.getData(DarwinismModVariables.PLAYER_VARIABLES).milkDrunkCount >= 7) {
				{
					DarwinismModVariables.PlayerVariables _vars = entity.getData(DarwinismModVariables.PLAYER_VARIABLES);
					_vars.isDarwinismPermanent = false;
					_vars.darwinismDrunkCount = 0;
					_vars.darwinismTarget = 0;
					_vars.milkDrunkCount = 0;
					_vars.markSyncDirty();
				}
				if (entity instanceof LivingEntity _entity)
					_entity.removeAllEffects();
				if (entity instanceof LivingEntity _entity)
					_entity.removeEffect(DarwinismModMobEffects.DARWINISM_3);
			}
		}
		if (entity instanceof LivingEntity _entity)
			_entity.removeAllEffects();
	}
}