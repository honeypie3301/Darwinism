package net.mcreator.potionofdarwinism.procedures;

import net.minecraft.world.phys.HitResult;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.core.BlockPos;

import net.mcreator.potionofdarwinism.network.PotionOfDarwinismModVariables;

public class AdaptationLogicProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		double sprintCounter = 0;
		double jumpCharge = 0;
		if (entity instanceof LivingEntity _livEnt0 && _livEnt0.swinging) {
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 60, 1, false, false));
		}
		if (world.getMaxLocalRawBrightness(BlockPos.containing(x, y, z)) < 3) {
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 220, 0, false, false));
		}
		if (entity.isSprinting()) {
			{
				entity.getCapability(PotionOfDarwinismModVariables.PLAYER_VARIABLES).ifPresent(capability -> {
					capability.sprintCounter = entity.getCapability(PotionOfDarwinismModVariables.PLAYER_VARIABLES).orElseGet(PotionOfDarwinismModVariables.PlayerVariables::new).sprintCounter + 1;
					capability.markSyncDirty();
				});
			}
			if (entity.getCapability(PotionOfDarwinismModVariables.PLAYER_VARIABLES).orElseGet(PotionOfDarwinismModVariables.PlayerVariables::new).sprintCounter > 60) {
				if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 60, 1, false, false));
			}
		} else {
			{
				entity.getCapability(PotionOfDarwinismModVariables.PLAYER_VARIABLES).ifPresent(capability -> {
					capability.sprintCounter = 0;
					capability.markSyncDirty();
				});
			}
		}
		if ((entity instanceof LivingEntity _livEnt ? _livEnt.getHealth() : -1) < 2) {
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 200, 3, false, false));
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 200, 4, false, false));
		} else if ((entity instanceof LivingEntity _livEnt ? _livEnt.getHealth() : -1) < 7) {
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 200, 1, false, false));
		}
		if ((entity instanceof Player _plr ? _plr.getFoodData().getFoodLevel() : 0) < 2 && Math.random() < 0.05) {
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(MobEffects.SATURATION, 1, 0, false, false));
		}
		if (entity.isShiftKeyDown() && entity.onGround()) {
			if (!(entity instanceof LivingEntity _livEnt15 && _livEnt15.hasEffect(MobEffects.JUMP))) {
				if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(MobEffects.JUMP, 10, 4, false, false));
			}
		} else {
			if (entity instanceof LivingEntity _livEnt17 && _livEnt17.hasEffect(MobEffects.JUMP)) {
				if (entity instanceof LivingEntity _entity)
					_entity.removeEffect(MobEffects.JUMP);
			}
		}
		if (entity instanceof LivingEntity _livEnt19 && _livEnt19.swinging
				&& entity.level().clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(5)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).getType() == HitResult.Type.BLOCK) {
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(MobEffects.DIG_SPEED, 100, 1, false, false));
		}
		if ((world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == Blocks.POWDER_SNOW || (world.getBlockState(BlockPos.containing(x, y - 1, z))).getBlock() == Blocks.POWDER_SNOW) {
			entity.setTicksFrozen(0);
		}
	}
}