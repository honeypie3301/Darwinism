package net.mcreator.potionofdarwinism.procedures;

import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;

import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;

import net.mcreator.potionofdarwinism.init.PotionOfDarwinismModMobEffects;

import javax.annotation.Nullable;

@EventBusSubscriber
public class LoginSafetyNetProcedure {
	@SubscribeEvent
	public static void onPlayerLoggedIn(PlayerEvent.PlayerLoggedInEvent event) {
		execute(event, event.getEntity());
	}

	public static void execute(Entity entity) {
		execute(null, entity);
	}

	private static void execute(@Nullable Event event, Entity entity) {
		if (entity == null)
			return;
		if (!(entity instanceof LivingEntity _livEnt0 && _livEnt0.hasEffect(PotionOfDarwinismModMobEffects.DARWINISM))) {
			if (entity instanceof LivingEntity _livingEntity1 && _livingEntity1.getAttributes().hasAttribute(Attributes.SAFE_FALL_DISTANCE))
				_livingEntity1.getAttribute(Attributes.SAFE_FALL_DISTANCE).setBaseValue(3);
			if (entity instanceof LivingEntity _livingEntity2 && _livingEntity2.getAttributes().hasAttribute(Attributes.FALL_DAMAGE_MULTIPLIER))
				_livingEntity2.getAttribute(Attributes.FALL_DAMAGE_MULTIPLIER).setBaseValue(1);
			if (entity instanceof LivingEntity _livingEntity3 && _livingEntity3.getAttributes().hasAttribute(Attributes.EXPLOSION_KNOCKBACK_RESISTANCE))
				_livingEntity3.getAttribute(Attributes.EXPLOSION_KNOCKBACK_RESISTANCE).setBaseValue(0);
			if (entity instanceof LivingEntity _livingEntity4 && _livingEntity4.getAttributes().hasAttribute(Attributes.BURNING_TIME))
				_livingEntity4.getAttribute(Attributes.BURNING_TIME).setBaseValue(1);
			if (entity instanceof LivingEntity _livingEntity5 && _livingEntity5.getAttributes().hasAttribute(Attributes.SWEEPING_DAMAGE_RATIO))
				_livingEntity5.getAttribute(Attributes.SWEEPING_DAMAGE_RATIO).setBaseValue(0);
			if (entity instanceof LivingEntity _livingEntity6 && _livingEntity6.getAttributes().hasAttribute(Attributes.KNOCKBACK_RESISTANCE))
				_livingEntity6.getAttribute(Attributes.KNOCKBACK_RESISTANCE).setBaseValue(0);
			if (entity instanceof LivingEntity _livingEntity7 && _livingEntity7.getAttributes().hasAttribute(Attributes.OXYGEN_BONUS))
				_livingEntity7.getAttribute(Attributes.OXYGEN_BONUS).setBaseValue(0);
			if (entity instanceof LivingEntity _livingEntity8 && _livingEntity8.getAttributes().hasAttribute(Attributes.SUBMERGED_MINING_SPEED))
				_livingEntity8.getAttribute(Attributes.SUBMERGED_MINING_SPEED).setBaseValue(0.2);
			if (entity instanceof LivingEntity _livingEntity9 && _livingEntity9.getAttributes().hasAttribute(Attributes.WATER_MOVEMENT_EFFICIENCY))
				_livingEntity9.getAttribute(Attributes.WATER_MOVEMENT_EFFICIENCY).setBaseValue(0);
		}
	}
}