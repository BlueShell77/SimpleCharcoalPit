package com.blueshell.simplecharcoalpit.block;

import javax.annotation.Nullable;

import com.blueshell.simplecharcoalpit.block.entity.CharringLogBlockEntity;
import com.blueshell.simplecharcoalpit.registry.ModBlockEntities;
import com.mojang.serialization.MapCodec;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.particles.ParticleTypes;

// A log that is actively smoldering inside a charcoal pit. While it is present, a block entity
// tracks the charring progress and, when sealed, slowly converts it into a block of charcoal.
public class CharringLogBlock extends BaseEntityBlock {
    public static final MapCodec<CharringLogBlock> CODEC = simpleCodec(CharringLogBlock::new);

    public CharringLogBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return CODEC;
    }

    @Override
    protected RenderShape getRenderShape(BlockState state) {
        return RenderShape.MODEL;
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new CharringLogBlockEntity(pos, state);
    }

    @Override
    @Nullable
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
        if (level.isClientSide) {
            return null;
        }
        return createTickerHelper(type, ModBlockEntities.CHARRING_LOG.get(), CharringLogBlockEntity::serverTick);
    }

    // Smoke seeps out of the top of the covered pit. Only logs that sit directly beneath the
    // covering layer trace upwards to the surface and emit smoke there.
    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        BlockPos.MutableBlockPos cursor = pos.mutable().move(Direction.UP);
        int maxClimb = 12;
        for (int i = 0; i < maxClimb; i++) {
            BlockState above = level.getBlockState(cursor);
            if (above.isAir()) {
                break;
            }
            // Still inside the pile of wood; this log is not at the surface, so it does not vent.
            if (above.is(BlockTags.LOGS) || above.is(this)) {
                return;
            }
            cursor.move(Direction.UP);
        }

        if (random.nextInt(3) != 0) {
            return;
        }

        double x = cursor.getX() + 0.5D + (random.nextDouble() - 0.5D) * 0.4D;
        double y = cursor.getY() + 0.1D;
        double z = cursor.getZ() + 0.5D + (random.nextDouble() - 0.5D) * 0.4D;
        level.addParticle(ParticleTypes.CAMPFIRE_COSY_SMOKE, x, y, z, 0.0D, 0.06D, 0.0D);
        if (random.nextInt(5) == 0) {
            level.addParticle(ParticleTypes.SMOKE, x, y, z, 0.0D, 0.04D, 0.0D);
        }
        if (random.nextInt(40) == 0) {
            level.playLocalSound(pos.getX() + 0.5D, pos.getY() + 0.5D, pos.getZ() + 0.5D,
                    SoundEvents.CAMPFIRE_CRACKLE, SoundSource.BLOCKS, 0.6F, 1.0F, false);
        }
    }
}
