package com.jsburg.clash.data;

import com.jsburg.clash.Clash;
import com.jsburg.clash.registry.AllEnchantments;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.neoforged.neoforge.common.data.DatapackBuiltinEntriesProvider;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import java.util.Set;

public class ClashData {

    public static void gatherData(GatherDataEvent event) {
        var generator = event.getGenerator();
        var pack = generator.getPackOutput();
        if (event.includeServer()) {
            generator.addProvider(true, new DatapackBuiltinEntriesProvider(pack, event.getLookupProvider(),
                        getRegistryBuilder(),
                        Set.of(Clash.MOD_ID)
                    ));
        }
    }

    private static RegistrySetBuilder getRegistryBuilder() {
        var builder = new RegistrySetBuilder();
        builder.add(Registries.ENCHANTMENT, AllEnchantments::bootstrap);
        return builder;
    }
}
