package com.blueshell.simplecharcoalpit.event;

import com.blueshell.simplecharcoalpit.SimpleCharcoalPit;
import com.blueshell.simplecharcoalpit.registry.ModBlocks;

import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

// Game (NeoForge) bus event handlers for the charcoal pit.
@EventBusSubscriber(modid = SimpleCharcoalPit.MODID)
public final class CharcoalPitEvents {

    // Lighting a log with flint and steel (or a fire charge) starts the pit smoldering instead of
    // placing a regular short-lived fire on top of it.
    @SubscribeEvent
    public static void onRightClickBlock(PlayerInteractEvent.RightClickBlock event) {
        ItemStack stack = event.getItemStack();
        boolean flintAndSteel = stack.is(Items.FLINT_AND_STEEL);
        boolean fireCharge = stack.is(Items.FIRE_CHARGE);
        if (!flintAndSteel && !fireCharge) {
            return;
        }

        Level level = event.getLevel();
        BlockPos pos = event.getPos();
        BlockState state = level.getBlockState(pos);
        if (!state.is(BlockTags.LOGS)) {
            return;
        }

        if (!level.isClientSide) {
            level.setBlockAndUpdate(pos, ModBlocks.CHARRING_LOG.get().defaultBlockState());
            level.playSound(null, pos,
                    flintAndSteel ? SoundEvents.FLINTANDSTEEL_USE : SoundEvents.FIRECHARGE_USE,
                    SoundSource.BLOCKS, 1.0F, level.getRandom().nextFloat() * 0.4F + 0.8F);

            Player player = event.getEntity();
            if (player == null || !player.getAbilities().instabuild) {
                if (flintAndSteel && player != null) {
                    EquipmentSlot slot = event.getHand() == InteractionHand.OFF_HAND ? EquipmentSlot.OFFHAND : EquipmentSlot.MAINHAND;
                    stack.hurtAndBreak(1, player, slot);
                } else {
                    stack.shrink(1);
                }
            }
        }

        event.setCanceled(true);
        event.setCancellationResult(InteractionResult.sidedSuccess(level.isClientSide));
    }

    private CharcoalPitEvents() {
    }
}
