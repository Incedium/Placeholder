package incedium.placeholder.client


import incedium.placeholder.client.PlaceholderClient.isMagnifying
import incedium.placeholder.client.PlaceholderClient.LOGGER

import incedium.placeholder.registries.ModComponents
import incedium.placeholder.registries.ModItems
import net.minecraft.client.MinecraftClient
import net.minecraft.client.util.math.MatrixStack
import net.minecraft.item.BlockItem
import net.minecraft.item.ItemDisplayContext
import net.minecraft.item.ItemStack
import net.minecraft.util.Arm
import net.minecraft.util.Hand
import net.minecraft.util.math.MathHelper
import net.minecraft.util.math.RotationAxis
import net.minecraft.util.math.Vec3d

object ModHeldItemRenderer {
    var inspectionStart = System.currentTimeMillis()

    fun renderItem(stack: ItemStack, matrices: MatrixStack, renderMode: ItemDisplayContext) {

        val player = MinecraftClient.getInstance().player
        if (isMagnifying && player != null && (player.activeItem.isOf(ModItems.MAGNIFYING_GLASS))) {

            val magnifyingHand = player.activeHand
            val isMagnifyingHand = (magnifyingHand == Hand.MAIN_HAND) xor renderMode.isLeftHand

            val msTime = System.currentTimeMillis() - inspectionStart

            val t0 = (msTime.toFloat() + 100) / 400
            val t1 = t0 * t0 * t0

            val t = (if ((msTime + 100) < 400) ((t1 * t1 * 3) - (t1 * t1 * t1 * 2)) else 1).toDouble()

            val mult = if (player.mainArm == Arm.RIGHT == (player.activeHand == Hand.MAIN_HAND) == isMagnifyingHand) 1 else -1


            matrices.push()

            if (isMagnifyingHand) {
                matrices.multiply(RotationAxis.POSITIVE_Y.rotation(Math.toRadians(80.0 * mult).toFloat() * t.toFloat()))
                matrices.multiply(RotationAxis.NEGATIVE_X.rotation(Math.toRadians(45.0).toFloat() * t.toFloat()))
                matrices.translate(Vec3d(-0.5 * mult, 0.5, -0.1).multiply(t))
            } else if ((if (magnifyingHand == Hand.MAIN_HAND) player.offHandStack else player.mainHandStack).get(ModComponents.MAGNIFYING_INFO) != null) {

                val direction = if (renderMode.isLeftHand) 1.0 else -1.0

                matrices.translate(Vec3d(0.5 * direction, 0.5 * direction, 0.5))
                val tickProgress = MinecraftClient.getInstance().renderTickCounter.getTickProgress(false)
                val h = MathHelper.lerp(tickProgress, player.lastRenderPitch, player.renderPitch)
                val i = MathHelper.lerp(tickProgress, player.lastRenderYaw, player.renderYaw)
                matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees((player.getPitch(tickProgress) - h) * 0.05f + (if (stack.item is BlockItem) 0f else -10f)))
                matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees((player.getYaw(tickProgress) - i) * 0.05f + (if (stack.item is BlockItem) 0f else 10f * mult * -1)))
                matrices.translate(Vec3d(-0.5 * direction, -0.5 * direction, -0.5))

                matrices.multiply(RotationAxis.POSITIVE_Y.rotation(Math.toRadians(80.0 * mult).toFloat() * t.toFloat()))
                matrices.multiply(RotationAxis.NEGATIVE_X.rotation(Math.toRadians(45.0).toFloat() * t.toFloat()))
                matrices.translate(Vec3d(0.2 * mult, 0.7, -0.2).multiply(t))
            }
        }
    }

    fun renderItemReturn(stack: ItemStack, matrices: MatrixStack, renderMode: ItemDisplayContext) {
        val player = MinecraftClient.getInstance().player
        if (isMagnifying && player != null && (player.activeItem.isOf(ModItems.MAGNIFYING_GLASS))) {
            matrices.pop()
        }
    }

    fun modifyItemSway(matrices: MatrixStack, tickProgress: Float, hand: Hand, stack: ItemStack) {}
}