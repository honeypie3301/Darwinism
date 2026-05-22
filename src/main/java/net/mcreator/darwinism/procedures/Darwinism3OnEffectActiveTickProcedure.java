package net.mcreator.darwinism.procedures;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.vehicle.MinecartTNT;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.entity.item.PrimedTnt;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.core.BlockPos;

import net.mcreator.darwinism.network.DarwinismModVariables;

import java.util.Comparator;

public class Darwinism3OnEffectActiveTickProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		if (world.getMaxLocalRawBrightness(BlockPos.containing(x, y, z)) < 3) {
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, (int) Double.POSITIVE_INFINITY, 0, false, false));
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
			if (entity.getData(DarwinismModVariables.PLAYER_VARIABLES).sprintCounter > 60) {
				if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, (int) Double.POSITIVE_INFINITY, 3, false, false));
			}
		} else {
			if (entity instanceof LivingEntity _entity)
				_entity.removeEffect(MobEffects.MOVEMENT_SPEED);
			{
				DarwinismModVariables.PlayerVariables _vars = entity.getData(DarwinismModVariables.PLAYER_VARIABLES);
				_vars.sprintCounter = 0;
				_vars.markSyncDirty();
			}
		}
		if (entity.isShiftKeyDown() && entity.onGround()) {
			if (!(entity instanceof LivingEntity _livEnt8 && _livEnt8.hasEffect(MobEffects.JUMP))) {
				if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(MobEffects.JUMP, 10, 7, false, false));
			}
		} else {
			if (entity instanceof LivingEntity _livEnt10 && _livEnt10.hasEffect(MobEffects.JUMP)) {
				if (entity instanceof LivingEntity _entity)
					_entity.removeEffect(MobEffects.JUMP);
			}
		}
		if ((world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == Blocks.POWDER_SNOW || (world.getBlockState(BlockPos.containing(x, y - 1, z))).getBlock() == Blocks.POWDER_SNOW) {
			entity.setTicksFrozen(0);
		}
		{
			final Vec3 _center = new Vec3(x, y, z);
			for (Entity entityiterator : world.getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate(6 / 2d), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center))).toList()) {
				if (entityiterator instanceof PrimedTnt || entityiterator instanceof Creeper) {
					if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
						_entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 100, 3, false, false));
				} else if (entityiterator instanceof MinecartTNT) {
					if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
						_entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 100, 4, false, false));
				}
			}
		}
		if (entity instanceof LivingEntity _livEnt23 && _livEnt23.hasEffect(MobEffects.MOVEMENT_SPEED)) {
			if (entity instanceof Player _player)
				_player.causeFoodExhaustion((float) (-0.05));
		}
		if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
			_entity.addEffect(new MobEffectInstance(MobEffects.REGENERATION, (int) Double.POSITIVE_INFINITY, (int) Math.round(entity.getData(DarwinismModVariables.PLAYER_VARIABLES).adrenaline / 3), false, false));
		if (entity.getData(DarwinismModVariables.PLAYER_VARIABLES).adrenaline > 0) {
			{
				DarwinismModVariables.PlayerVariables _vars = entity.getData(DarwinismModVariables.PLAYER_VARIABLES);
				_vars.adrenaline = entity.getData(DarwinismModVariables.PLAYER_VARIABLES).adrenaline - 0.05;
				_vars.markSyncDirty();
			}
		}
		if (entity instanceof LivingEntity _entity) {
			AttributeInstance _attrInst = _entity.getAttribute(Attributes.STEP_HEIGHT);
			if (_attrInst != null)
				_attrInst.setBaseValue(1);
		}
	}
}