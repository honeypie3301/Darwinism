package net.mcreator.darwinism.procedures;

import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;

import net.mcreator.darwinism.network.DarwinismModVariables;
import net.mcreator.darwinism.init.DarwinismModMobEffects;

import javax.annotation.Nullable;

@EventBusSubscriber
public class ResetDarwinismOnDeathProcedure {
	@SubscribeEvent
	public static void onPlayerRespawned(PlayerEvent.PlayerRespawnEvent event) {
		execute(event, event.getEntity());
	}

	public static void execute(Entity entity) {
		execute(null, entity);
	}

	private static void execute(@Nullable Event event, Entity entity) {
		if (entity == null)
			return;
		if (entity.getData(DarwinismModVariables.PLAYER_VARIABLES).isDarwinismPermanent == true) {
			{
				DarwinismModVariables.PlayerVariables _vars = entity.getData(DarwinismModVariables.PLAYER_VARIABLES);
				_vars.isDarwinismPermanent = false;
				_vars.darwinismDrunkCount = 0;
				_vars.darwinismTarget = 0;
				_vars.milkDrunkCount = 0;
				_vars.markSyncDirty();
			}
			if (entity instanceof LivingEntity _entity)
				_entity.removeEffect(DarwinismModMobEffects.DARWINISM_3);
		}
	}
}