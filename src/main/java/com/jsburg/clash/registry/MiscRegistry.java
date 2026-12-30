package com.jsburg.clash.registry;

import com.jsburg.clash.Clash;
import com.jsburg.clash.entity.GreatbladeSlashEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;


public class MiscRegistry {

    // TAGS
    public static final TagKey<EntityType<?>> PORKY = makeEntityTypeTag("porky_entities");
    public static final TagKey<Item> SPEAR_ENCHANTABLE = makeItemTag("spear_enchantable");
    public static final TagKey<Item> SWEPT_ENCHANTABLE = makeItemTag("swept_axe_enchantable");

    private static TagKey<EntityType<?>> makeEntityTypeTag(String id) {
        return TagKey.create(Registries.ENTITY_TYPE, Clash.rl(id));
    }
    private static TagKey<Item> makeItemTag(String id) {
        return TagKey.create(Registries.ITEM, Clash.rl(id));
    }

    //ENTITY TYPES
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES = DeferredRegister.create(Registries.ENTITY_TYPE, Clash.MOD_ID);

    public static final DeferredHolder<EntityType<?>, EntityType<Entity>> GREATBLADE_SLASH = registerEntityType("greatblade_slash",
            EntityType.Builder.of(GreatbladeSlashEntity::new, MobCategory.MISC)
                    .sized(3, 3).clientTrackingRange(4).updateInterval(20).fireImmune().noSummon()
    );
    public static final DeferredHolder<EntityType<?>, EntityType<Entity>> GREATBLADE_SLASH_EXECUTIONER = registerEntityType("greatblade_slash_executioner",
            EntityType.Builder.of(GreatbladeSlashEntity::new, MobCategory.MISC)
                    //im doing this just to make it smaller. IDK what to do otherwise.
                    .sized(1, 3).clientTrackingRange(4).updateInterval(20).fireImmune().noSummon()
    );

    private static <T extends Entity> DeferredHolder<EntityType<? extends Entity>, EntityType<T>> registerEntityType(String id, EntityType.Builder<T> builder) {
        return ENTITY_TYPES.register(id, () -> builder.build(Clash.MOD_ID + ":" + id));
    }

}
