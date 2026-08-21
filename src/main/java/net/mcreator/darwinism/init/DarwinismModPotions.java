/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.darwinism.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.core.registries.Registries;

import net.mcreator.darwinism.DarwinismMod;

public class DarwinismModPotions {
	public static final DeferredRegister<Potion> REGISTRY = DeferredRegister.create(Registries.POTION, DarwinismMod.MODID);
	public static final DeferredHolder<Potion, Potion> DARWINISM_1_BOTTLE = REGISTRY.register("darwinism_1_bottle", () -> new Potion(new MobEffectInstance(DarwinismModMobEffects.DARWINISM, 3600, 0, false, true)));
	public static final DeferredHolder<Potion, Potion> DARWINISM_2_BOTTLE = REGISTRY.register("darwinism_2_bottle", () -> new Potion(new MobEffectInstance(DarwinismModMobEffects.DARWINISM_2, 4000, 1, false, true)));
	public static final DeferredHolder<Potion, Potion> DARWINISM_3_BOTTLE = REGISTRY.register("darwinism_3_bottle", () -> new Potion(new MobEffectInstance(DarwinismModMobEffects.DARWINISM_3, 5000, 2, false, true)));
	public static final DeferredHolder<Potion, Potion> MILK_BOTTLE = REGISTRY.register("milk_bottle", () -> new Potion(new MobEffectInstance(DarwinismModMobEffects.MILK_EFFECT, 60, 0, true, false)));
}