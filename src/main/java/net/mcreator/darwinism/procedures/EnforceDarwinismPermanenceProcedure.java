package net.mcreator.darwinism.procedures;

import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffectInstance;

import net.mcreator.darwinism.network.DarwinismModVariables;
import net.mcreator.darwinism.init.DarwinismModMobEffects;

import javax.annotation.Nullable;

@EventBusSubscriber
public class EnforceDarwinismPermanenceProcedure {
	@SubscribeEvent
	public static void onPlayerTick(PlayerTickEvent.Post event) {
		execute(event, event.getEntity());
	}

	public static void execute(Entity entity) {
		execute(null, entity);
	}

	private static void execute(@Nullable Event event, Entity entity) {
		if (entity == null)
			return;
		if (entity.level().getGameTime() % 20 == 0) {
			if (entity.getData(DarwinismModVariables.PLAYER_VARIABLES).isDarwinismPermanent == true) {
				if (!(entity instanceof LivingEntity _livEnt0 && _livEnt0.hasEffect(DarwinismModMobEffects.DARWINISM_3))) {
					if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
						_entity.addEffect(new MobEffectInstance(DarwinismModMobEffects.DARWINISM_3, (int) Double.POSITIVE_INFINITY, 2, true, false));
				}
			}
		}
	}
}