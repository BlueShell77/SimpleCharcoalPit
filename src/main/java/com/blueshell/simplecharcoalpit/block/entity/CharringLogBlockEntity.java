package com.blueshell.simplecharcoalpit.block.entity;

import com.blueshell.simplecharcoalpit.Config;
import com.blueshell.simplecharcoalpit.registry.ModBlockEntities;
import com.blueshell.simplecharcoalpit.registry.ModBlocks;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.core.HolderLookup;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

// Tracks the smoldering progress of a single log within a charcoal pit.
public class CharringLogBlockEntity extends BlockEntity {
    // How often (in ticks) a smoldering log tries to ignite neighbouring logs.
    private static final int SPREAD_INTERVAL = 20;
    // Upper bound on how many logs we will walk when measuring a pit, to keep the scan cheap.
    private static final int PIT_SCAN_CAP = 4096;

    private int progress;
    private int exposedTime;
    // Number of logs in the connected pit, measured once this log starts charring (0 = not measured).
    private int pitSize;

    public CharringLogBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.CHARRING_LOG.get(), pos, state);
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state, CharringLogBlockEntity be) {
        boolean sealed = isCovered(level, pos);

        // The fire creeps through the touching pile of wood regardless of whether it is sealed yet.
        if (level.getGameTime() % SPREAD_INTERVAL == 0) {
            spreadToNeighbours(level, pos);
        }

        if (sealed) {
            be.exposedTime = 0;
            // Measure the pit once charring actually begins; bigger pits cook for longer.
            if (be.pitSize <= 0) {
                be.pitSize = countPitLogs(level, pos);
            }
            be.progress++;
            if (be.progress >= be.getTargetTime()) {
                level.setBlockAndUpdate(pos, ModBlocks.CHARCOAL_PILE.get().defaultBlockState());
                level.playSound(null, pos, SoundEvents.FIRE_EXTINGUISH, SoundSource.BLOCKS, 0.5F, 2.6F);
                return;
            }
        } else {
            // An uncovered log just burns away to nothing instead of yielding charcoal.
            be.exposedTime++;
            if (be.exposedTime >= Config.BURNOUT_TIME.get()) {
                level.setBlockAndUpdate(pos, Blocks.AIR.defaultBlockState());
                level.playSound(null, pos, SoundEvents.FIRE_EXTINGUISH, SoundSource.BLOCKS, 0.5F, 1.6F);
                return;
            }
        }
        be.setChanged();
    }

    // Total cook time for this log, scaled by how many logs share the pit.
    private int getTargetTime() {
        int logs = Math.max(1, pitSize);
        long target = (long) Config.CHARRING_TIME.get() + (long) Config.CHARRING_TIME_PER_LOG.get() * (logs - 1L);
        return (int) Math.min(Integer.MAX_VALUE, target);
    }

    // Flood fills the connected pile of logs (raw and smoldering) to size the pit.
    private static int countPitLogs(Level level, BlockPos start) {
        java.util.Set<BlockPos> visited = new java.util.HashSet<>();
        java.util.ArrayDeque<BlockPos> queue = new java.util.ArrayDeque<>();
        BlockPos origin = start.immutable();
        visited.add(origin);
        queue.add(origin);

        int count = 0;
        while (!queue.isEmpty() && count < PIT_SCAN_CAP) {
            BlockPos pos = queue.poll();
            count++;
            for (Direction direction : Direction.values()) {
                BlockPos neighbour = pos.relative(direction);
                if (visited.contains(neighbour)) {
                    continue;
                }
                BlockState state = level.getBlockState(neighbour);
                if (state.is(BlockTags.LOGS) || state.is(ModBlocks.CHARRING_LOG.get())) {
                    BlockPos immutable = neighbour.immutable();
                    visited.add(immutable);
                    queue.add(immutable);
                }
            }
        }
        return count;
    }

    // Ignites raw logs that touch this smoldering log, letting a fire lit on one corner travel
    // through the whole stack.
    private static void spreadToNeighbours(Level level, BlockPos pos) {
        for (Direction direction : Direction.values()) {
            BlockPos neighbour = pos.relative(direction);
            BlockState neighbourState = level.getBlockState(neighbour);
            if (neighbourState.is(BlockTags.LOGS)) {
                level.setBlockAndUpdate(neighbour, ModBlocks.CHARRING_LOG.get().defaultBlockState());
            }
        }
    }

    // A log is "covered" when every one of its faces touches either more pit material (logs,
    // smoldering logs, finished charcoal) or a non-flammable solid block. Any exposed face that
    // is air, fire, or a flammable block leaves the pit unsealed.
    private static boolean isCovered(Level level, BlockPos pos) {
        boolean requireSturdy = Config.REQUIRE_STURDY_COVER.get();
        for (Direction direction : Direction.values()) {
            BlockPos neighbour = pos.relative(direction);
            BlockState neighbourState = level.getBlockState(neighbour);

            if (neighbourState.isAir() || neighbourState.is(BlockTags.FIRE)) {
                return false;
            }

            // Material that is part of the pit itself always counts as sealed.
            if (neighbourState.is(BlockTags.LOGS)
                    || neighbourState.is(ModBlocks.CHARRING_LOG.get())
                    || neighbourState.is(ModBlocks.CHARCOAL_PILE.get())) {
                continue;
            }

            // Otherwise the neighbour must be a non-flammable cover block.
            if (neighbourState.isFlammable(level, neighbour, direction.getOpposite())) {
                return false;
            }
            if (requireSturdy && !neighbourState.isFaceSturdy(level, neighbour, direction.getOpposite())) {
                return false;
            }
        }
        return true;
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.putInt("Progress", progress);
        tag.putInt("ExposedTime", exposedTime);
        tag.putInt("PitSize", pitSize);
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        progress = tag.getInt("Progress");
        exposedTime = tag.getInt("ExposedTime");
        pitSize = tag.getInt("PitSize");
    }
}
