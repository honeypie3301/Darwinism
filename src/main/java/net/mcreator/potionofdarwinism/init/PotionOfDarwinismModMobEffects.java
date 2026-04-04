/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.potionofdarwinism.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.event.entity.living.MobEffectEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.core.registries.Registries;

import net.mcreator.potionofdarwinism.procedures.DarwinismEffectExpiresProcedure;
import net.mcreator.potionofdarwinism.procedures.Darwinism2EffectExpiresProcedure;
import net.mcreator.potionofdarwinism.potion.DarwinismMobEffect;
import net.mcreator.potionofdarwinism.potion.Darwinism3MobEffect;
import net.mcreator.potionofdarwinism.potion.Darwinism2MobEffect;
import net.mcreator.potionofdarwinism.PotionOfDarwinismMod;

@EventBusSubscriber
public class PotionOfDarwinismModMobEffects {
	public static final DeferredRegister<MobEffect> REGISTRY = DeferredRegister.create(Registries.MOB_EFFECT, PotionOfDarwinismMod.MODID);
	public static final DeferredHolder<MobEffect, MobEffect> DARWINISM = REGISTRY.register("darwinism", () -> new DarwinismMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> DARWINISM_2 = REGISTRY.register("darwinism_2", () -> new Darwinism2MobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> DARWINISM_3 = REGISTRY.register("darwinism_3", () -> new Darwinism3MobEffect());

	@SubscribeEvent
	public static void onEffectRemoved(MobEffectEvent.Remove event) {
		MobEffectInstance effectInstance = event.getEffectInstance();
		if (effectInstance != null) {
			expireEffects(event.getEntity(), effectInstance);
		}
	}

	@SubscribeEvent
	public static void onEffectExpired(MobEffectEvent.Expired event) {
		MobEffectInstance effectInstance = event.getEffectInstance();
		if (effectInstance != null) {
			expireEffects(event.getEntity(), effectInstance);
		}
	}

	private static void expireEffects(Entity entity, MobEffectInstance effectInstance) {
		if (effectInstance.getEffect().is(DARWINISM)) {
			DarwinismEffectExpiresProcedure.execute(entity);
		} else if (effectInstance.getEffect().is(DARWINISM_2)) {
			Darwinism2EffectExpiresProcedure.execute(entity);
		} else if (effectInstance.getEffect().is(DARWINISM_3)) {
			Darwinism2EffectExpiresProcedure.execute(entity);
		}
	}
}