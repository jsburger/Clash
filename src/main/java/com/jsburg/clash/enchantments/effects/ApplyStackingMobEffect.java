package com.jsburg.clash.enchantments.effects;


import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.core.RegistryCodecs;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.enchantment.EnchantedItemInUse;
import net.minecraft.world.item.enchantment.LevelBasedValue;
import net.minecraft.world.item.enchantment.effects.EnchantmentEntityEffect;
import net.minecraft.world.phys.Vec3;

import java.util.Optional;

import static com.jsburg.clash.util.MiscHelper.assumeFalse;

public record ApplyStackingMobEffect(
		HolderSet<MobEffect> toApply, LevelBasedValue minDuration, LevelBasedValue maxDuration,
		LevelBasedValue minAmplifier, LevelBasedValue maxAmplifier,
		Optional<Boolean> stackAmplifier, Optional<Boolean> stackDuration
) implements EnchantmentEntityEffect {
	public static final MapCodec<ApplyStackingMobEffect> CODEC = RecordCodecBuilder.mapCodec(
			map -> map.group(
							RegistryCodecs.homogeneousList(Registries.MOB_EFFECT).fieldOf("to_apply").forGetter(ApplyStackingMobEffect::toApply),
							LevelBasedValue.CODEC.fieldOf("min_duration").forGetter(ApplyStackingMobEffect::minDuration),
							LevelBasedValue.CODEC.fieldOf("max_duration").forGetter(ApplyStackingMobEffect::maxDuration),
							LevelBasedValue.CODEC.fieldOf("min_amplifier").forGetter(ApplyStackingMobEffect::minAmplifier),
							LevelBasedValue.CODEC.fieldOf("max_amplifier").forGetter(ApplyStackingMobEffect::maxAmplifier),
							Codec.BOOL.optionalFieldOf("stack_amplifier").forGetter(ApplyStackingMobEffect::stackAmplifier),
							Codec.BOOL.optionalFieldOf("stack_duration").forGetter(ApplyStackingMobEffect::stackDuration)
					)
					.apply(map, ApplyStackingMobEffect::new)
	);


	@Override
	public void apply(ServerLevel pLevel, int pEnchantmentLevel, EnchantedItemInUse pItem, Entity pEntity, Vec3 pOrigin) {
		if (pEntity instanceof LivingEntity livingentity) {
			RandomSource randomsource = livingentity.getRandom();
			Optional<Holder<MobEffect>> optional = this.toApply.getRandomElement(randomsource);
			if (optional.isPresent()) {
				int duration = Math.round(Mth.randomBetween(randomsource, this.minDuration.calculate(pEnchantmentLevel), this.maxDuration.calculate(pEnchantmentLevel)) * 20.0F);
				int amplifier = Math.max(0, Math.round(Mth.randomBetween(randomsource, this.minAmplifier.calculate(pEnchantmentLevel), this.maxAmplifier.calculate(pEnchantmentLevel))));
				if (livingentity.hasEffect(optional.get())) {
					var effect = livingentity.getEffect(optional.get());
					// +1 because potions start at 0, so 0 needs to = 1, 2 needs to = 3, etc
					if (assumeFalse(this.stackAmplifier)) amplifier += effect.getAmplifier() + 1;
					if (assumeFalse(this.stackDuration)) duration += effect.getDuration();
				}
				livingentity.addEffect(new MobEffectInstance(optional.get(), duration, amplifier));
			}
		}
	}

	@Override
	public MapCodec<ApplyStackingMobEffect> codec() {
		return CODEC;
	}
}
