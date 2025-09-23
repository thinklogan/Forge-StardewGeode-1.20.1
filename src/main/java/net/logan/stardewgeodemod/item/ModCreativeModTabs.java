package net.logan.stardewgeodemod.item;

import net.logan.stardewgeodemod.StardewgeodeMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativeModTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, StardewgeodeMod.MOD_ID);

    public static final RegistryObject<CreativeModeTab> STARDEWGEODE_TAB = CREATIVE_MODE_TABS.register("stardewgeode_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.GEODE.get()))
                    .title(Component.translatable("creativetab.stardewgeode_tab"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(ModItems.GEODE.get());
                        output.accept(ModItems.MAGMA_GEODE.get());


                    })
                    .build());


    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
