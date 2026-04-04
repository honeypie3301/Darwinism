package net.mcreator.potionofdarwinism.procedures;

import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;

public class AttributeResetProcedure {

    public static void execute(Entity entity) {
        if (!(entity instanceof LivingEntity living))
            return;
        var attrs = living.getAttributes();
        if (attrs.hasAttribute(Attributes.SAFE_FALL_DISTANCE))
            living.getAttribute(Attributes.SAFE_FALL_DISTANCE).setBaseValue(3);
        if (attrs.hasAttribute(Attributes.FALL_DAMAGE_MULTIPLIER))
            living.getAttribute(Attributes.FALL_DAMAGE_MULTIPLIER).setBaseValue(1);
        if (attrs.hasAttribute(Attributes.EXPLOSION_KNOCKBACK_RESISTANCE))
            living.getAttribute(Attributes.EXPLOSION_KNOCKBACK_RESISTANCE).setBaseValue(0);
        if (attrs.hasAttribute(Attributes.BURNING_TIME))
            living.getAttribute(Attributes.BURNING_TIME).setBaseValue(1);
        if (attrs.hasAttribute(Attributes.SWEEPING_DAMAGE_RATIO))
            living.getAttribute(Attributes.SWEEPING_DAMAGE_RATIO).setBaseValue(0);
        if (attrs.hasAttribute(Attributes.KNOCKBACK_RESISTANCE))
            living.getAttribute(Attributes.KNOCKBACK_RESISTANCE).setBaseValue(0);
        if (attrs.hasAttribute(Attributes.OXYGEN_BONUS))
            living.getAttribute(Attributes.OXYGEN_BONUS).setBaseValue(0);
        if (attrs.hasAttribute(Attributes.SUBMERGED_MINING_SPEED))
            living.getAttribute(Attributes.SUBMERGED_MINING_SPEED).setBaseValue(0.2);
        if (attrs.hasAttribute(Attributes.WATER_MOVEMENT_EFFICIENCY))
            living.getAttribute(Attributes.WATER_MOVEMENT_EFFICIENCY).setBaseValue(0);
        if (attrs.hasAttribute(Attributes.STEP_HEIGHT))
            living.getAttribute(Attributes.STEP_HEIGHT).setBaseValue(0.6);
    }
}