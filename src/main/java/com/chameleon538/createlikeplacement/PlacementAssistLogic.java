package com.chameleon538.createlikeplacement;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.FenceBlock;
import net.minecraft.world.level.block.IronBarsBlock;
import net.minecraft.world.level.block.WallBlock;

public class PlacementAssistLogic {
    private static final int MAX_CHAIN_DISTANCE = 16;

    private PlacementAssistLogic() {
    }

    public static boolean supportsBlock(Block block) {
        return block instanceof FenceBlock
            || block instanceof WallBlock
            || block instanceof IronBarsBlock;
    }

    public static BlockPos findExtensionTarget(Level level, BlockPos startPos, Direction face, Block blockToPlace) {
        BlockState startState = level.getBlockState(startPos);
        if (!startState.is(blockToPlace)) {
            return null;
        }

        BlockPos cursor = startPos;
        for (int i = 0; i < MAX_CHAIN_DISTANCE; i++) {
            BlockPos next = cursor.relative(face);
            BlockState nextState = level.getBlockState(next);

            if (nextState.is(blockToPlace)) {
                cursor = next;
                continue;
            }

            if (nextState.canBeReplaced()) {
                return next;
            }

            return null;
        }

        return null;
    }

    public static BlockPos findVerticalExtensionTarget(Level level, BlockPos startPos, Block blockToPlace) {
        return findExtensionTarget(level, startPos, Direction.UP, blockToPlace);
    }

    public static boolean placeSingleBlock(Level level, BlockPos targetPos, Block blockToPlace, ItemStack itemStack, Player player) {
        if (!level.getBlockState(targetPos).canBeReplaced()) {
            return false;
        }

        level.setBlock(targetPos, blockToPlace.defaultBlockState(), 3);
        if (!player.isCreative()) {
            itemStack.shrink(1);
        }
        return true;
    }
}
