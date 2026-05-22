package net.mcreator.darwinism.procedures;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.core.BlockPos;

import net.mcreator.darwinism.network.DarwinismModVariables;

public class Darwinism2OnEffectActiveTickProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		if (world.getBrightness(LightLayer.SKY, BlockPos.containing(x, y, z)) < 3) {
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, (int) Double.POSITIVE_INFINITY, 0, true, false));
		} else {
			if (entity instanceof LivingEntity _entity)
				_entity.removeEffect(MobEffects.NIGHT_VISION);
		}
		if (entity.isSprinting()) {
			{
				DarwinismModVariables.PlayerVariables _vars = entity.getData(DarwinismModVariables.PLAYER_VARIABLES);
				_vars.sprintCounter = entity.getData(DarwinismModVariables.PLAYER_VARIABLES).sprintCounter + 1;
				_vars.markSyncDirty();
			}
			if (entity.getData(DarwinismModVariables.PLAYER_VARIABLES).sprintCounter > 50) {
				if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, (int) Double.POSITIVE_INFINITY, 2, false, false));
			}
		} else {
			{
				DarwinismModVariables.PlayerVariables _vars = entity.getData(DarwinismModVariables.PLAYER_VARIABLES);
				_vars.sprintCounter = 0;
				_vars.markSyncDirty();
			}
			if (entity instanceof LivingEntity _entity)
				_entity.removeEffect(MobEffects.MOVEMENT_SPEED);
		}
		if (entity.isShiftKeyDown() && entity.onGround()) {
			if (!(entity instanceof LivingEntity _livEnt8 && _livEnt8.hasEffect(MobEffects.JUMP))) {
				if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(MobEffects.JUMP, (int) Double.POSITIVE_INFINITY, 5, false, false));
			}
		} else {
			if (entity instanceof LivingEntity _livEnt10 && _livEnt10.hasEffect(MobEffects.JUMP)) {
				if (entity instanceof LivingEntity _entity)
					_entity.removeEffect(MobEffects.JUMP);
			}
		}
		if ((entity instanceof LivingEntity _livEnt ? _livEnt.getHealth() : -1) < 2) {
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 200, 4, false, false));
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 200, 5, false, false));
		} else if ((entity instanceof LivingEntity _livEnt ? _livEnt.getHealth() : -1) < 7) {
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 200, 1, false, false));
		}
		if ((world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == Blocks.POWDER_SNOW || (world.getBlockState(BlockPos.containing(x, y - 1, z))).getBlock() == Blocks.POWDER_SNOW) {
			entity.setTicksFrozen(0);
		}
	}
}