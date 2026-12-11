package incedium.placeholder.client

import incedium.placeholder.client.PlaceholderClient.isMagnifying
import incedium.placeholder.registries.ModComponents
import incedium.placeholder.registries.ModItems
import net.minecraft.client.MinecraftClient
import net.minecraft.client.render.entity.model.PlayerEntityModel
import net.minecraft.client.render.entity.state.PlayerEntityRenderState
import net.minecraft.util.Hand

object ModPlayerEntityModel {
    fun modifyArmRotation(model: PlayerEntityModel, state: PlayerEntityRenderState) {
        val player = MinecraftClient.getInstance().player
        if (player != null) {
            if (isMagnifying && player.activeItem.item == ModItems.MAGNIFYING_GLASS) {
                val arm = if (player.activeHand == Hand.MAIN_HAND) model.rightArm else model.leftArm
                val mult = if (player.activeHand == Hand.MAIN_HAND) 1 else -1
                arm.pitch += Math.toRadians(-60.0 + state.pitch).toFloat()
                arm.yaw += Math.toRadians(state.relativeHeadYaw.toDouble()).toFloat()
                arm.roll += Math.toRadians(10.0 * mult).toFloat()

                if ((if (player.activeHand == Hand.MAIN_HAND) player.offHandStack else player.mainHandStack).get(
                        ModComponents.MAGNIFYING_INFO) != null) {
                    val oppositeArm = if (player.activeHand == Hand.MAIN_HAND) model.leftArm else model.rightArm
                    val oppositeMult = mult * -1
                    oppositeArm.pitch += Math.toRadians(-60.0 + state.pitch).toFloat()
                    oppositeArm.yaw += Math.toRadians(state.relativeHeadYaw.toDouble()).toFloat()
                    oppositeArm.roll += Math.toRadians(10.0 * oppositeMult).toFloat()
                }
            }
        }
    }
}