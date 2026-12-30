package com.jsburg.clash.enchantments.conditions;

import com.google.common.collect.ImmutableSet;
import com.jsburg.clash.enchantments.AllEnchantmentParts;
import com.mojang.serialization.MapCodec;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.parameters.LootContextParam;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemConditionType;

import java.util.Set;

public record EntityHasDiedCondition() implements LootItemCondition {
	private static final EntityHasDiedCondition INSTANCE = new EntityHasDiedCondition();
	public static final MapCodec<EntityHasDiedCondition> CODEC = MapCodec.unit(INSTANCE);

	@Override
	public LootItemConditionType getType() {
		//Called "clash:lethal_attack" in data
		return AllEnchantmentParts.Conditions.ON_KILL.value();
	}

	@Override
	public Set<LootContextParam<?>> getReferencedContextParams() {
		return ImmutableSet.of(LootContextParams.THIS_ENTITY);
	}

	@Override
	public boolean test(LootContext lootContext) {
		var entity = lootContext.getParam(LootContextParams.THIS_ENTITY);
		if (entity instanceof LivingEntity living) {
			return living.isDeadOrDying();
		}
		return false;
	}

	public static LootItemCondition.Builder wasLethalAttack() {
		return () -> INSTANCE;
	}
}
