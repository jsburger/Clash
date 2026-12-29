package com.jsburg.clash.weapons.util;

import com.jsburg.clash.enchantments.EnchantHelper;
import com.jsburg.clash.registry.AllEnchantments;
import net.minecraft.world.item.ItemStack;

import static net.minecraft.util.Mth.floor;

public interface IChargeWeapon {

	int getMinBaseCharge();
	int getMaxBaseCharge();

	default int getMaxCharge(ItemStack stack) {
		var value = EnchantHelper.modifyValueForEnchantment(AllEnchantments.MODIFY_MAX_CHARGE.get(), stack, getMaxBaseCharge());
		return floor(Math.max(value, 0));
	}

	default int getMinCharge(ItemStack stack) {
		var value = EnchantHelper.modifyValueForEnchantment(AllEnchantments.MODIFY_CHARGE_TIME.get(), stack, getMinBaseCharge());
		return floor(Math.max(value, 0));
	}

}
