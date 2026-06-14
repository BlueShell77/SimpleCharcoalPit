package com.blueshell.simplecharcoalpit.registry;

import java.util.function.Supplier;

import com.blueshell.simplecharcoalpit.SimpleCharcoalPit;
import com.blueshell.simplecharcoalpit.block.entity.CharringLogBlockEntity;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES = DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, SimpleCharcoalPit.MODID);

    public static final Supplier<BlockEntityType<CharringLogBlockEntity>> CHARRING_LOG = BLOCK_ENTITIES.register("charring_log",
            () -> BlockEntityType.Builder.of(CharringLogBlockEntity::new, ModBlocks.CHARRING_LOG.get()).build(null));

    private ModBlockEntities() {
    }
}
