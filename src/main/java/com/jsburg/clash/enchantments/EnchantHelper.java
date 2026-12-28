package com.jsburg.clash.enchantments;

import com.jsburg.clash.registry.AllEnchantments;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.effects.EnchantmentValueEffect;
import org.apache.commons.lang3.mutable.MutableFloat;

public class EnchantHelper {
	private static final RandomSource internalRandom = RandomSource.create();

	public static float modifyValueForEnchantment(DataComponentType<EnchantmentValueEffect> enchant, ItemStack stack, float baseValue) {
		var value = new MutableFloat(baseValue);
		//Absolutely crazy that this is private by default.
		EnchantmentHelper.runIterationOnItem(stack, ((enchantment, level) -> {
			enchantment.value().modifyUnfilteredValue(enchant, internalRandom, level, value);
		}));
		return value.floatValue();
	}
}
