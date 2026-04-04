/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.potionofdarwinism.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.effect.MobEffectInstance;

import net.mcreator.potionofdarwinism.PotionOfDarwinismMod;

public class PotionOfDarwinismModPotions {
	public static final DeferredRegister<Potion> REGISTRY = DeferredRegister.create(ForgeRegistries.POTIONS, PotionOfDarwinismMod.MODID);
	public static final RegistryObject<Potion> DARWINISM_POTION = REGISTRY.register("darwinism_potion", () -> new Potion(new MobEffectInstance(PotionOfDarwinismModMobEffects.DARWINISM.get(), 3600, 0, false, true)));
	public static final RegistryObject<Potion> DARWINISM_POTION_2 = REGISTRY.register("darwinism_potion_2", () -> new Potion(new MobEffectInstance(PotionOfDarwinismModMobEffects.DARWINISM_2.get(), 4500, 1, false, true)));
}