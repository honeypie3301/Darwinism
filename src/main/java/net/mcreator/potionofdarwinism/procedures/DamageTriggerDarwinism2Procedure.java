package net.mcreator.potionofdarwinism.procedures;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.event.entity.living.LivingAttackEvent;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;

import net.mcreator.potionofdarwinism.network.PotionOfDarwinismModVariables;
import net.mcreator.potionofdarwinism.init.PotionOfDarwinismModMobEffects;

import javax.annotation.Nullable;

@Mod.EventBusSubscriber
public class DamageTriggerDarwinism2Procedure {
	@SubscribeEvent
	public static void onEntityAttacked(LivingAttackEvent event) {
		if (event != null && event.getEntity() != null) {
			execute(event, event.getEntity(), event.getAmount());
		}
	}

	public static void execute(Entity entity, double amount) {
		execute(null, entity, amount);
	}

	private static void execute(@Nullable Event event, Entity entity, double amount) {
		if (entity == null)
			return;
		if (entity instanceof LivingEntity _livEnt0 && _livEnt0.hasEffect(PotionOfDarwinismModMobEffects.DARWINISM_2.get()) && amount > 0) {
			{
				entity.getCapability(PotionOfDarwinismModVariables.PLAYER_VARIABLES).ifPresent(capability -> {
					capability.darwinismAdrenaline = entity.getCapability(PotionOfDarwinismModVariables.PLAYER_VARIABLES).orElseGet(PotionOfDarwinismModVariables.PlayerVariables::new).darwinismAdrenaline + 2;
					capability.markSyncDirty();
				});
			}
			if (entity.getCapability(PotionOfDarwinismModVariables.PLAYER_VARIABLES).orElseGet(PotionOfDarwinismModVariables.PlayerVariables::new).darwinismAdrenaline > 15) {
				{
					entity.getCapability(PotionOfDarwinismModVariables.PLAYER_VARIABLES).ifPresent(capability -> {
						capability.darwinismAdrenaline = 15;
						capability.markSyncDirty();
					});
				}
			}
		}
	}
}