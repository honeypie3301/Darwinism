package net.mcreator.potionofdarwinism.procedures;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.entity.vehicle.MinecartTNT;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.entity.item.PrimedTnt;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.core.BlockPos;

import net.mcreator.potionofdarwinism.network.PotionOfDarwinismModVariables;

import java.util.Comparator;

public class AdaptationLogic2Procedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		if (entity instanceof LivingEntity _livEnt0 && _livEnt0.swinging) {
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 100, 2, false, false));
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
					_entity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 120, 2, false, false));
			}
		} else {
			{
				entity.getCapability(PotionOfDarwinismModVariables.PLAYER_VARIABLES).ifPresent(capability -> {
					capability.sprintCounter = 0;
					capability.markSyncDirty();
				});
			}
		}
		if ((entity instanceof Player _plr ? _plr.getFoodData().getFoodLevel() : 0) < 2 && Math.random() < 0.1) {
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(MobEffects.SATURATION, 1, 0, false, false));
		}
		if (entity.isShiftKeyDown() && entity.onGround()) {
			if (!(entity instanceof LivingEntity _livEnt10 && _livEnt10.hasEffect(MobEffects.JUMP))) {
				if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(MobEffects.JUMP, 10, 6, false, false));
			}
		} else {
			if (entity instanceof LivingEntity _livEnt12 && _livEnt12.hasEffect(MobEffects.JUMP)) {
				if (entity instanceof LivingEntity _entity)
					_entity.removeEffect(MobEffects.JUMP);
			}
		}
		if (entity instanceof LivingEntity _livEnt14 && _livEnt14.swinging
				&& entity.level().clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(5)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).getType() == HitResult.Type.BLOCK) {
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(MobEffects.DIG_SPEED, 150, 2, false, false));
		}
		if ((world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == Blocks.POWDER_SNOW || (world.getBlockState(BlockPos.containing(x, y - 1, z))).getBlock() == Blocks.POWDER_SNOW) {
			entity.setTicksFrozen(0);
		}
		if ((world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == Blocks.WATER || (world.getBlockState(BlockPos.containing(x, y - 1, z))).getBlock() == Blocks.WATER) {
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(MobEffects.DOLPHINS_GRACE, 150, 1, false, false));
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(MobEffects.CONDUIT_POWER, 150, 1, false, false));
		}
		{
			final Vec3 _center = new Vec3(x, y, z);
			for (Entity entityiterator : world.getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate(6 / 2d), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center))).toList()) {
				if (entityiterator instanceof PrimedTnt || entityiterator instanceof Creeper) {
					if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
						_entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 100, 3, false, false));
				} else if (entityiterator instanceof MinecartTNT) {
					if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
						_entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 100, 3, false, false));
				}
			}
		}
		if (entity instanceof LivingEntity _livEnt34 && _livEnt34.hasEffect(MobEffects.MOVEMENT_SPEED)) {
			if (entity instanceof Player _player)
				_player.causeFoodExhaustion((float) (-0.013));
		}
		if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
			_entity.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 60,
					(int) Math.round(entity.getCapability(PotionOfDarwinismModVariables.PLAYER_VARIABLES).orElseGet(PotionOfDarwinismModVariables.PlayerVariables::new).darwinismAdrenaline / 3), false, false));
		if (entity.getCapability(PotionOfDarwinismModVariables.PLAYER_VARIABLES).orElseGet(PotionOfDarwinismModVariables.PlayerVariables::new).darwinismAdrenaline > 0) {
			{
				entity.getCapability(PotionOfDarwinismModVariables.PLAYER_VARIABLES).ifPresent(capability -> {
					capability.darwinismAdrenaline = entity.getCapability(PotionOfDarwinismModVariables.PLAYER_VARIABLES).orElseGet(PotionOfDarwinismModVariables.PlayerVariables::new).darwinismAdrenaline - 0.05;
					capability.markSyncDirty();
				});
			}
		}
	}
}