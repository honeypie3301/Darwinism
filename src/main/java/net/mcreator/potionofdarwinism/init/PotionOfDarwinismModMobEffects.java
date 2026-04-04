/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.potionofdarwinism.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.event.entity.living.LivingDeathEvent;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffect;

import net.mcreator.potionofdarwinism.procedures.RespawnSafetyNetProcedure;
import net.mcreator.potionofdarwinism.procedures.RespawnSafetyNet2Procedure;
import net.mcreator.potionofdarwinism.procedures.DarwinismOnEntityHurtProcedure;
import net.mcreator.potionofdarwinism.potion.DarwinismMobEffect;
import net.mcreator.potionofdarwinism.potion.Darwinism2MobEffect;
import net.mcreator.potionofdarwinism.PotionOfDarwinismMod;

@Mod.EventBusSubscriber
public class PotionOfDarwinismModMobEffects {
	public static final DeferredRegister<MobEffect> REGISTRY = DeferredRegister.create(ForgeRegistries.MOB_EFFECTS, PotionOfDarwinismMod.MODID);
	public static final RegistryObject<MobEffect> DARWINISM = REGISTRY.register("darwinism", () -> new DarwinismMobEffect());
	public static final RegistryObject<MobEffect> DARWINISM_2 = REGISTRY.register("darwinism_2", () -> new Darwinism2MobEffect());

	@SubscribeEvent
	public static void onMobHurt(LivingHurtEvent event) {
		LivingEntity entity = event.getEntity();
		if (entity.hasEffect(PotionOfDarwinismModMobEffects.DARWINISM.get())) {
			DarwinismOnEntityHurtProcedure.execute(event.getSource(), entity);
		} else if (entity.hasEffect(PotionOfDarwinismModMobEffects.DARWINISM_2.get())) {
			DarwinismOnEntityHurtProcedure.execute(event.getSource(), entity);
		}
	}

	@SubscribeEvent
	public static void onMobRemoved(LivingDeathEvent event) {
		LivingEntity entity = event.getEntity();
		Entity.RemovalReason reason = entity.getRemovalReason();
		if (reason != null && reason == Entity.RemovalReason.KILLED) {
			if (entity.hasEffect(PotionOfDarwinismModMobEffects.DARWINISM.get())) {
				RespawnSafetyNetProcedure.execute(entity);
			} else if (entity.hasEffect(PotionOfDarwinismModMobEffects.DARWINISM_2.get())) {
				RespawnSafetyNet2Procedure.execute(entity);
			}
		}
	}
}