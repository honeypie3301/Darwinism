package net.mcreator.potionofdarwinism.procedures;

import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;

import net.mcreator.potionofdarwinism.network.PotionOfDarwinismModVariables;
import net.mcreator.potionofdarwinism.init.PotionOfDarwinismModMobEffects;

import javax.annotation.Nullable;

@EventBusSubscriber
public class DamageTriggerDarwinism2Procedure {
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
		if (entity instanceof LivingEntity _livEnt0 && _livEnt0.hasEffect(PotionOfDarwinismModMobEffects.DARWINISM_2) && amount > 0) {
			{
				PotionOfDarwinismModVariables.PlayerVariables _vars = entity.getData(PotionOfDarwinismModVariables.PLAYER_VARIABLES);
				_vars.darwinismAdrenaline = entity.getData(PotionOfDarwinismModVariables.PLAYER_VARIABLES).darwinismAdrenaline + 2;
				_vars.markSyncDirty();
			}
			if (entity.getData(PotionOfDarwinismModVariables.PLAYER_VARIABLES).darwinismAdrenaline > 15) {
				{
					PotionOfDarwinismModVariables.PlayerVariables _vars = entity.getData(PotionOfDarwinismModVariables.PLAYER_VARIABLES);
					_vars.darwinismAdrenaline = 15;
					_vars.markSyncDirty();
				}
			}
		}
	}
}