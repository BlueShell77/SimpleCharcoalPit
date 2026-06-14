package com.blueshell.simplecharcoalpit;

import org.slf4j.Logger;

import com.blueshell.simplecharcoalpit.registry.ModBlockEntities;
import com.blueshell.simplecharcoalpit.registry.ModBlocks;
import com.blueshell.simplecharcoalpit.registry.ModItems;
import com.mojang.logging.LogUtils;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(SimpleCharcoalPit.MODID)
public class SimpleCharcoalPit {
    // Define mod id in a common place for everything to reference
    public static final String MODID = "simplecharcoalpit";
    // Directly reference a slf4j logger
    public static final Logger LOGGER = LogUtils.getLogger();

    // Creative tab holding the mod's items
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> CHARCOAL_PIT_TAB = CREATIVE_MODE_TABS.register("charcoal_pit_tab",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.simplecharcoalpit"))
                    .icon(() -> new ItemStack(Items.CHARCOAL))
                    .displayItems((parameters, output) -> {
                        output.accept(ModItems.CHARCOAL_BLOCK_ITEM.get());
                        output.accept(Items.CHARCOAL);
                    })
                    .build());

    public SimpleCharcoalPit(IEventBus modEventBus, ModContainer modContainer) {
        // Register all of the mod's deferred registers to the mod event bus.
        ModBlocks.BLOCKS.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);
        ModBlockEntities.BLOCK_ENTITIES.register(modEventBus);
        CREATIVE_MODE_TABS.register(modEventBus);

        // Register our mod's ModConfigSpec so that FML can create and load the config file for us
        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }
}
