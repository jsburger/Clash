package com.jsburg.clash.registry;

import com.jsburg.clash.Clash;
import com.jsburg.clash.enchantments.MarkerEnchantment;
import com.jsburg.clash.enchantments.axe.ButcheryEnchantment;
import com.jsburg.clash.enchantments.axe.RampageEnchantment;
import com.jsburg.clash.enchantments.axe.RetaliationEnchantment;
import com.jsburg.clash.enchantments.conditions.EntityHasDiedCondition;
import com.jsburg.clash.enchantments.effects.ApplyStackingMobEffect;
import com.jsburg.clash.enchantments.greatblade.CrushingEnchantment;
import com.jsburg.clash.enchantments.greatblade.ThrumEnchantment;
import com.jsburg.clash.enchantments.greatblade.WhirlingEnchant;
import com.jsburg.clash.enchantments.spear.DashEnchantment;
import com.jsburg.clash.enchantments.spear.JabEnchantment;
import com.jsburg.clash.weapons.GreatbladeItem;
import com.jsburg.clash.weapons.JumpRodItem;
import com.jsburg.clash.weapons.SpearItem;
import com.jsburg.clash.weapons.SweptAxeItem;
import com.mojang.serialization.Codec;
import net.minecraft.advancements.critereon.DamageSourcePredicate;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderSet;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.enchantment.*;
import net.minecraft.world.item.enchantment.Enchantment.Rarity;
import net.minecraft.world.item.enchantment.EnchantmentCategory;
import net.minecraft.world.item.enchantment.effects.*;
import net.minecraft.world.level.storage.loot.parameters.LootContextParam;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSet;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.predicates.DamageSourceCondition;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.List;
import java.util.Optional;
import java.util.function.UnaryOperator;

import static com.jsburg.clash.enchantments.conditions.EntityHasDiedCondition.wasLethalAttack;
import static net.minecraft.advancements.critereon.DamageSourcePredicate.Builder.damageType;
import static net.minecraft.world.level.storage.loot.predicates.DamageSourceCondition.hasDamageSource;

public class AllEnchantments {

    public static final DeferredRegister<Enchantment> ENCHANTMENTS = DeferredRegister.create(Registries.ENCHANTMENT, Clash.MOD_ID);

    public static final EnchantmentCategory SPEAR = EnchantmentCategory.create("spear", item -> (item instanceof SpearItem));
    public static final EnchantmentCategory SWEPT = EnchantmentCategory.create("swept", item -> (item instanceof SweptAxeItem));
    public static final EnchantmentCategory GREATBLADE = EnchantmentCategory.create("greatblade", item -> (item instanceof GreatbladeItem));
    public static final EnchantmentCategory AGILITY_ITEMS = EnchantmentCategory.create("agility", item -> (item instanceof SpearItem || item instanceof JumpRodItem));

    //public static final DeferredHolder<Enchantment, FlurryEnchantment> FLURRY = ENCHANTMENTS.register("flurry", () -> new FlurryEnchantment(Rarity.UNCOMMON, SPEAR, EquipmentSlot.MAINHAND));
//    public static final RegistryObject<Enchantment> LUNGE = ENCHANTMENTS.register("lunge", () -> new ThrustEnchantment(Enchantment.Rarity.UNCOMMON, SPEAR, EquipmentSlotType.MAINHAND));
    //public static final RegistryObject<Enchantment> SWEET_SPOT = ENCHANTMENTS.register("sweet_spot", () -> new TipperEnchantment(Rarity.RARE, SPEAR, EquipmentSlot.MAINHAND));
    public static final RegistryObject<Enchantment> AGILITY = ENCHANTMENTS.register("agility", () -> new DashEnchantment(Rarity.RARE, AGILITY_ITEMS, EquipmentSlot.MAINHAND));
    public static final RegistryObject<Enchantment> JAB = ENCHANTMENTS.register("jab", () -> new JabEnchantment(Rarity.VERY_RARE, SPEAR, EquipmentSlot.MAINHAND));

    public static final RegistryObject<Enchantment> BUTCHERY = ENCHANTMENTS.register("butchery", () -> new ButcheryEnchantment(Rarity.UNCOMMON, SWEPT, EquipmentSlot.MAINHAND));
    //public static final RegistryObject<Enchantment> RAMPAGE = ENCHANTMENTS.register("rampage", () -> new RampageEnchantment(Rarity.RARE, SWEPT, EquipmentSlot.MAINHAND));
    public static final RegistryObject<Enchantment> RETALIATION = ENCHANTMENTS.register("retaliation", () -> new RetaliationEnchantment(Rarity.COMMON, SWEPT, EquipmentSlot.MAINHAND));

    public static final RegistryObject<Enchantment> SAILING = ENCHANTMENTS.register("sailing", () -> new MarkerEnchantment(10, 30, Rarity.UNCOMMON, GREATBLADE, EquipmentSlot.MAINHAND));
    public static final RegistryObject<Enchantment> CRUSHING = ENCHANTMENTS.register("crushing", () -> new CrushingEnchantment(Rarity.COMMON, GREATBLADE, EquipmentSlot.MAINHAND));
    public static final RegistryObject<Enchantment> EXECUTIONER = ENCHANTMENTS.register("executioner", () -> new MarkerEnchantment(17, 50, Rarity.VERY_RARE, GREATBLADE, EquipmentSlot.MAINHAND));
    public static final RegistryObject<Enchantment> THRUM = ENCHANTMENTS.register("thrum", () -> new ThrumEnchantment(Rarity.COMMON, GREATBLADE, EquipmentSlot.MAINHAND));
    public static final RegistryObject<Enchantment> WHIRLING = ENCHANTMENTS.register("whirling", () -> new WhirlingEnchant(Rarity.COMMON, GREATBLADE, EquipmentSlot.MAINHAND));

    public static final DeferredRegister<DataComponentType<?>> ENCHANTMENT_COMPONENTS = DeferredRegister.create(Registries.ENCHANTMENT_EFFECT_COMPONENT_TYPE, Clash.MOD_ID);
    //Todo: Effects registry

    //Changes charge time of all IChargeWeapons
    public static final DeferredHolder<DataComponentType<?>, DataComponentType<EnchantmentValueEffect>> MODIFY_CHARGE_TIME =
            registerEnchantmentEffect(
            "modify_min_charge_time", builder -> builder.persistent(EnchantmentValueEffect.CODEC));
    //Changes charge time of all IChargeWeapons
    public static final DeferredHolder<DataComponentType<?>, DataComponentType<EnchantmentValueEffect>> MODIFY_MAX_CHARGE =
            simpleValueEffect("modify_max_charge_time");
    //Todo: replace this with a normal damage modifier with a condition. Too complex for now. Needs spear attack reworked.
    //Affects damage of Sweet Spot
    public static final DeferredHolder<DataComponentType<?>, DataComponentType<EnchantmentValueEffect>> SWEET_SPOT_DAMAGE =
            simpleValueEffect("spear_sweet_spot_damage_modifier");
    //Used for Jab's slowness effect
    public static final DeferredHolder<DataComponentType<?>, DataComponentType<List<ConditionalEffect<EnchantmentEntityEffect>>>> POST_SPEAR_STAB =
        effectWith("post_spear_stab", EnchantmentEntityEffect.CODEC, LootContextParamSets.ENCHANTED_ENTITY);

    public static final ResourceKey<Enchantment> FLURRY = key("flurry");
    public static final ResourceKey<Enchantment> SWEET_SPOT = key("sweet_spot");
    public static final ResourceKey<Enchantment> RAMPAGE = key("rampage");

    private enum WEIGHTS {
        UNCOMMON;
    }

    public static void bootstrap(BootstrapContext<Enchantment> context) {
        HolderGetter<Item> itemGetter = context.lookup(Registries.ITEM);
        HolderGetter<Enchantment> enchantmentGetter = context.lookup(Registries.ENCHANTMENT);
        var spearEnchants = itemGetter.getOrThrow(MiscRegistry.SPEAR_ENCHANTABLE);
        var sweptEnchants = itemGetter.getOrThrow(MiscRegistry.SWEPT_ENCHANTABLE);
        register(context, FLURRY,
                Enchantment.enchantment(
                        Enchantment.definition(
                                spearEnchants,
                                spearEnchants,
                                5,//Weight
                                3, //Max level
                                new Enchantment.Cost(1, 8), //Min Cost
                                new Enchantment.Cost(11, 10), //Max Cost
                                1, //Anvil cost
                                EquipmentSlotGroup.MAINHAND //Active slots
                        ))
                        .withSpecialEffect(MODIFY_CHARGE_TIME.get(), new AddValue(LevelBasedValue.perLevel(-1)))
                        .withEffect(EnchantmentEffectComponents.ATTRIBUTES, new EnchantmentAttributeEffect(
                                Clash.rl("flurry_bonus"), Attributes.ATTACK_SPEED, LevelBasedValue.perLevel(.2f), AttributeModifier.Operation.ADD_VALUE
                        ))
                );
        register(context, SWEET_SPOT,
                Enchantment.enchantment(
                        Enchantment.definition(
                                spearEnchants,
                                spearEnchants,
                                2,
                                1,
                                Enchantment.constantCost(22),
                                Enchantment.constantCost(50),
                                4,
                                EquipmentSlotGroup.HAND
                        ))
                        .withSpecialEffect(SWEET_SPOT_DAMAGE.get(), new MultiplyValue(LevelBasedValue.constant(2)))
                );

        register(context, RAMPAGE,
                Enchantment.enchantment(
                        Enchantment.definition(
                                sweptEnchants,
                                sweptEnchants,
                                2,
                                3,
                                Enchantment.dynamicCost(10, 8),
                                Enchantment.dynamicCost(18, 8),
                                4,
                                EquipmentSlotGroup.MAINHAND
                        ))
                        .withEffect(
                                EnchantmentEffectComponents.POST_ATTACK,
                                EnchantmentTarget.ATTACKER,
                                EnchantmentTarget.VICTIM,
                                new ApplyStackingMobEffect(
                                        HolderSet.direct(AllEffects.RAMPAGING),
                                        //Values in seconds
                                        new LevelBasedValue.Linear(1.5f, 1f),
                                        new LevelBasedValue.Linear(1.5f, 1f),
                                        //Potions start at 0 potency
                                        new LevelBasedValue.Constant(0),
                                        new LevelBasedValue.Constant(0),
                                        Optional.of(true),
                                        Optional.of(false)
                                        ),
                                wasLethalAttack()
                                        .and(hasDamageSource(damageType().isDirect(true)))
                        )

                );
    }
    private static void register(BootstrapContext<Enchantment> context, ResourceKey<Enchantment> key, Enchantment.Builder enchantment) {
        context.register(key, enchantment.build(key.location()));
    }

    private static ResourceKey<Enchantment> key(String name) {
        return ResourceKey.create(Registries.ENCHANTMENT, Clash.rl(name));
    }

    private static <T> DeferredHolder<DataComponentType<?>, DataComponentType<T>> registerEnchantmentEffect(String name, UnaryOperator<DataComponentType.Builder<T>> supplier) {
        return ENCHANTMENT_COMPONENTS.register(name, () -> (supplier.apply(DataComponentType.builder())).build());
    }
    private static DeferredHolder<DataComponentType<?>, DataComponentType<EnchantmentValueEffect>> simpleValueEffect(String name) {
        return registerEnchantmentEffect(name, builder -> builder.persistent(EnchantmentValueEffect.CODEC));
    }
    private static DeferredHolder<DataComponentType<?>, DataComponentType<List<ConditionalEffect<EnchantmentEntityEffect>>>> effectWithEntityContext(String name) {
        return registerEnchantmentEffect(name, builder -> builder.persistent(ConditionalEffect.codec(EnchantmentEntityEffect.CODEC, LootContextParamSets.ENCHANTED_ENTITY).listOf()));
    }
    private static <T> DeferredHolder<DataComponentType<?>, DataComponentType<List<ConditionalEffect<T>>>> effectWith(String name, Codec<T> codec, LootContextParamSet context) {
        return registerEnchantmentEffect(name, builder -> builder.persistent(ConditionalEffect.codec(codec, context).listOf()));
    }



}
