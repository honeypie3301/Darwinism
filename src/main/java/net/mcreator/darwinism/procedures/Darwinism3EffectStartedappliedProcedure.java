package net.mcreator.darwinism.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Mth;
import net.minecraft.network.chat.Component;

import net.mcreator.darwinism.network.DarwinismModVariables;
import net.mcreator.darwinism.init.DarwinismModMobEffects;
import net.mcreator.darwinism.DarwinismMod;

public class Darwinism3EffectStartedappliedProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		if (entity.getData(DarwinismModVariables.PLAYER_VARIABLES).isDarwinismPermanent == false) {
			{
				DarwinismModVariables.PlayerVariables _vars = entity.getData(DarwinismModVariables.PLAYER_VARIABLES);
				_vars.darwinismDrunkCount = entity.getData(DarwinismModVariables.PLAYER_VARIABLES).darwinismDrunkCount + 1;
				_vars.markSyncDirty();
			}
			if (entity.getData(DarwinismModVariables.PLAYER_VARIABLES).darwinismTarget == 0) {
				{
					DarwinismModVariables.PlayerVariables _vars = entity.getData(DarwinismModVariables.PLAYER_VARIABLES);
					_vars.darwinismTarget = Mth.nextInt(RandomSource.create(), 4, 7);
					_vars.markSyncDirty();
				}
			}
			if (entity.getData(DarwinismModVariables.PLAYER_VARIABLES).darwinismDrunkCount >= entity.getData(DarwinismModVariables.PLAYER_VARIABLES).darwinismTarget) {
				{
					DarwinismModVariables.PlayerVariables _vars = entity.getData(DarwinismModVariables.PLAYER_VARIABLES);
					_vars.isDarwinismPermanent = true;
					_vars.markSyncDirty();
				}
				if (entity instanceof LivingEntity _entity)
					_entity.removeEffect(DarwinismModMobEffects.DARWINISM_3);
				if (entity instanceof Player _player && !_player.level().isClientSide())
					_player.displayClientMessage(Component.literal("\u00A79Your DNA has permanently altered."), true);
			}
		}
		if (entity instanceof LivingEntity _livEnt3 && _livEnt3.hasEffect(DarwinismModMobEffects.DARWINISM_3)) {
			if (entity instanceof LivingEntity _entity)
				_entity.removeEffect(DarwinismModMobEffects.DARWINISM_2);
			if (entity instanceof LivingEntity _entity)
				_entity.removeEffect(DarwinismModMobEffects.DARWINISM);
		}
		DarwinismMod.queueServerWork(45, () -> {
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(MobEffects.POISON, 40, 0, false, false));
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 80, 0, false, false));
		});
	}
}