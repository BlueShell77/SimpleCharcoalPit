package com.blueshell.simplecharcoalpit.registry;

import com.blueshell.simplecharcoalpit.SimpleCharcoalPit;
import com.blueshell.simplecharcoalpit.block.CharringLogBlock;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(SimpleCharcoalPit.MODID);

    // The transient block that represents a log actively smoldering inside a sealed pit.
    public static final DeferredBlock<CharringLogBlock> CHARRING_LOG = BLOCKS.register("charring_log",
            () -> new CharringLogBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_BLACK)
                    .strength(2.0F)
                    .sound(SoundType.WOOD)
                    .lightLevel(state -> 3)
                    .ignitedByLava()
                    .noLootTable()));

    // The finished product of the pit: a loose pile of charcoal that drops a single charcoal when
    // mined. It has no block item of its own; it is only created by a completed charcoal pit.
    public static final DeferredBlock<Block> CHARCOAL_PILE = BLOCKS.register("charcoal_pile",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_BLACK)
                    .strength(2.0F)
                    .sound(SoundType.STONE)));

    // A craftable storage block of charcoal, mirroring vanilla's block of coal.
    public static final DeferredBlock<Block> CHARCOAL_BLOCK = BLOCKS.register("charcoal_block",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_BLACK)
                    .strength(5.0F, 6.0F)
                    .sound(SoundType.STONE)));

    private ModBlocks() {
    }
}
