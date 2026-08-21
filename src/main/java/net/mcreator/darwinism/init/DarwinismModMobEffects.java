/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.darwinism.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.core.registries.Registries;

import net.mcreator.darwinism.potion.MilkEffectMobEffect;
import net.mcreator.darwinism.potion.DarwinismMobEffect;
import net.mcreator.darwinism.potion.Darwinism3MobEffect;
import net.mcreator.darwinism.potion.Darwinism2MobEffect;
import net.mcreator.darwinism.DarwinismMod;

public class DarwinismModMobEffects {
	public static final DeferredRegister<MobEffect> REGISTRY = DeferredRegister.create(Registries.MOB_EFFECT, DarwinismMod.MODID);
	public static final DeferredHolder<MobEffect, MobEffect> DARWINISM = REGISTRY.register("darwinism", () -> new DarwinismMobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> DARWINISM_2 = REGISTRY.register("darwinism_2", () -> new Darwinism2MobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> DARWINISM_3 = REGISTRY.register("darwinism_3", () -> new Darwinism3MobEffect());
	public static final DeferredHolder<MobEffect, MobEffect> MILK_EFFECT = REGISTRY.register("milk_effect", () -> new MilkEffectMobEffect());
}