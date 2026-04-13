package com.chameleon538.createlikeplacement;

import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

@EventBusSubscriber(modid = CreateLikePlacementMod.MOD_ID)
public class CommonPlacementEvents {

    private CommonPlacementEvents() {
    }

    @SubscribeEvent
    public static void onRightClickBlock(PlayerInteractEvent.RightClickBlock event) {
        if (event.getLevel().isClientSide()) {
            return;
        }

        ItemStack stack = event.getItemStack();
        if (!(stack.getItem() instanceof BlockItem blockItem)) {
            return;
        }

        Player player = event.getEntity();
        if (!player.isShiftKeyDown()) {
            return;
        }

        Block blockToPlace = blockItem.getBlock();
        if (!PlacementAssistLogic.supportsBlock(blockToPlace)) {
            return;
        }

        Level level = (Level) event.getLevel();
        BlockPos suggestedPos = PlacementAssistLogic.findVerticalExtensionTarget(level, event.getPos(), blockToPlace);

        if (suggestedPos == null) {
            return;
        }

        if (PlacementAssistLogic.placeSingleBlock(level, suggestedPos, blockToPlace, stack, player)) {
            event.setCanceled(true);
            event.setCancellationResult(InteractionResult.SUCCESS);
        }
    }
}
