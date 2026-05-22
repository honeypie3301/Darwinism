package net.mcreator.darwinism.procedures;

import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;

import net.mcreator.darwinism.network.DarwinismModVariables;
import net.mcreator.darwinism.init.DarwinismModMobEffects;

import javax.annotation.Nullable;

@EventBusSubscriber
public class DynamicRegenerationProcedure {
	@SubscribeEvent
	public static void onEntityAttacked(LivingIncomingDamageEvent event) {
		if (event.getEntity() != null) {
			execute(event, event.getEntity(), event.getAmount());
		}
	}

	public static void execute(Entity entity, double amount) {
		execute(null, entity, amount);
	}

	private static void execute(@Nullable Event event, Entity entity, double amount) {
		if (entity == null)
			return;
		if (entity instanceof LivingEntity _livEnt0 && _livEnt0.hasEffect(DarwinismModMobEffects.DARWINISM_3) && amount > 0) {
			{
				DarwinismModVariables.PlayerVariables _vars = entity.getData(DarwinismModVariables.PLAYER_VARIABLES);
				_vars.adrenaline = entity.getData(DarwinismModVariables.PLAYER_VARIABLES).adrenaline + 2;
				_vars.markSyncDirty();
			}
			if (entity.getData(DarwinismModVariables.PLAYER_VARIABLES).adrenaline > 15) {
				{
					DarwinismModVariables.PlayerVariables _vars = entity.getData(DarwinismModVariables.PLAYER_VARIABLES);
					_vars.adrenaline = 15;
					_vars.markSyncDirty();
				}
			}
		}
	}
}