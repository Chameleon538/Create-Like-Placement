package com.chameleon538.createlikeplacement;

import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.world.phys.AABB;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RenderHighlightEvent;

@EventBusSubscriber(modid = CreateLikePlacementMod.MOD_ID, value = Dist.CLIENT)
public final class ClientPlacementPreviewEvents {

    private ClientPlacementPreviewEvents() {
    }

    @SubscribeEvent
    public static void onRenderBlockHighlight(RenderHighlightEvent.Block event) {
        Minecraft minecraft = Minecraft.getInstance();
        LocalPlayer player = minecraft.player;
        if (player == null || !player.isShiftKeyDown()) {
            return;
        }

        ItemStack stack = player.getMainHandItem();
        if (!(stack.getItem() instanceof BlockItem blockItem)) {
            return;
        }

        Block blockToPlace = blockItem.getBlock();
        if (!PlacementAssistLogic.supportsBlock(blockToPlace)) {
            return;
        }

        if (!(event.getTarget() instanceof BlockHitResult blockHitResult)) {
            return;
        }

        Level level = player.level();
        BlockPos targetPos = PlacementAssistLogic.findVerticalExtensionTarget(level, blockHitResult.getBlockPos(), blockToPlace);
        if (targetPos == null) {
            return;
        }

        BlockState previewState = blockToPlace.defaultBlockState();
        VoxelShape shape = previewState.getShape(level, targetPos, CollisionContext.of(player));
        if (shape.isEmpty()) {
            shape = Shapes.block();
        }

        Vec3 cameraPos = event.getCamera().getPosition();
        double x = targetPos.getX() - cameraPos.x;
        double y = targetPos.getY() - cameraPos.y;
        double z = targetPos.getZ() - cameraPos.z;

        VertexConsumer vertexConsumer = event.getMultiBufferSource().getBuffer(RenderType.lines());
        AABB bounds = shape.bounds();
        LevelRenderer.renderLineBox(
            event.getPoseStack(),
            vertexConsumer,
            x + bounds.minX,
            y + bounds.minY,
            z + bounds.minZ,
            x + bounds.maxX,
            y + bounds.maxY,
            z + bounds.maxZ,
            0.25F,
            0.9F,
            1.0F,
            0.9F
        );
    }
}
