package com.jsburg.clash.enchantments;

import com.jsburg.clash.Clash;
import com.jsburg.clash.enchantments.conditions.EntityHasDiedCondition;
import com.jsburg.clash.enchantments.effects.ApplyStackingMobEffect;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.enchantment.effects.EnchantmentEntityEffect;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemConditionType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class AllEnchantmentParts {

	public static class Conditions {
		public static DeferredRegister<LootItemConditionType> REGISTRY = DeferredRegister.create(BuiltInRegistries.LOOT_CONDITION_TYPE, Clash.MOD_ID);

		public static Holder<LootItemConditionType> ON_KILL = register("lethal_attack", EntityHasDiedCondition.CODEC);


		private static DeferredHolder<LootItemConditionType, LootItemConditionType> register(String name, MapCodec<? extends LootItemCondition> codec) {
			return REGISTRY.register(name, () -> new LootItemConditionType(codec));
		}
	}

	public static class EntityEffects {
		public static DeferredRegister<MapCodec<? extends EnchantmentEntityEffect>> REGISTRY = DeferredRegister.create(BuiltInRegistries.ENCHANTMENT_ENTITY_EFFECT_TYPE, Clash.MOD_ID);

		static {
			bootstrap();
		}

		protected static void bootstrap() {
			register("stacking_mob_effect", () -> ApplyStackingMobEffect.CODEC);
		}

		private static void register(String name, Supplier<MapCodec<? extends EnchantmentEntityEffect>> supplier) {
			REGISTRY.register(name, supplier);
		}

	}

}
