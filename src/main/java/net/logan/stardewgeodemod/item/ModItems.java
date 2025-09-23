package net.logan.stardewgeodemod.item;

import net.logan.stardewgeodemod.StardewgeodeMod;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, StardewgeodeMod.MOD_ID);

    public static final RegistryObject<Item> GEODE = ITEMS.register("geode",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> MAGMA_GEODE = ITEMS.register("magma_geode",
            () -> new Item(new Item.Properties()));


    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
