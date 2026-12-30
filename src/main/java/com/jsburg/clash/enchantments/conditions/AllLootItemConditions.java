package com.jsburg.clash.enchantments.conditions;

import com.jsburg.clash.Clash;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemConditionType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class AllLootItemConditions {
	public static DeferredRegister<LootItemConditionType> CONDITIONS = DeferredRegister.create(BuiltInRegistries.LOOT_CONDITION_TYPE, Clash.MOD_ID);

	public static Holder<LootItemConditionType> ON_KILL = register("lethal_attack", EntityHasDiedCondition.CODEC);

	private static DeferredHolder<LootItemConditionType, LootItemConditionType> register(String name, MapCodec<? extends LootItemCondition> codec) {
		return CONDITIONS.register(name, () -> new LootItemConditionType(codec));
	}
}
