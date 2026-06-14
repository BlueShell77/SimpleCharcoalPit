package com.blueshell.simplecharcoalpit.registry;

import com.blueshell.simplecharcoalpit.SimpleCharcoalPit;

import net.minecraft.world.item.BlockItem;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(SimpleCharcoalPit.MODID);

    public static final DeferredItem<BlockItem> CHARCOAL_BLOCK_ITEM = ITEMS.registerSimpleBlockItem(ModBlocks.CHARCOAL_BLOCK);

    private ModItems() {
    }
}
