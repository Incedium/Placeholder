package incedium.placeholder.client

import incedium.placeholder.Placeholder.id
import incedium.placeholder.client.PlaceholderClient.isMagnifying
import incedium.placeholder.registries.ModComponents
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry
import net.minecraft.client.MinecraftClient
import net.minecraft.util.Hand
import kotlin.compareTo
import kotlin.div
import kotlin.math.sin

object ModHudElements {
    fun init() {
        HudElementRegistry.addLast(
            id("inspection_tooltip")
        ) { drawCtx, tickProgress ->

            val client = MinecraftClient.getInstance()
            val player = client.player

            if (player != null) {
                if (isMagnifying) {
                    val inspectionStart = ModHeldItemRenderer.inspectionStart

                    if (System.currentTimeMillis() - inspectionStart > 250 && client.options.perspective.isFirstPerson) {

                        val stack = if (player.activeHand == Hand.MAIN_HAND) player.offHandStack else player.mainHandStack ?: return@addLast
                        val info = stack.get(ModComponents.MAGNIFYING_INFO) ?: return@addLast

                        var maxWidth = 0
                        for (line in info) if (client.textRenderer.getWidth(line) > maxWidth) maxWidth = client.textRenderer.getWidth(line)

                        val matrices = drawCtx.matrices

                        matrices.pushMatrix()

                        val shear = sin((System.currentTimeMillis() - inspectionStart) / 10000f) / 2

                        matrices.translate(client.window.scaledWidth / 2f, client.window.scaledHeight / 2f)
                        matrices.shearX(shear)
                        matrices.translate(-client.window.scaledWidth / 2f, -client.window.scaledHeight / 2f)

                        drawCtx.fillGradient(
                            (client.window.scaledWidth - maxWidth) / 2 - 8,
                            (client.window.scaledHeight - info.size * client.textRenderer.fontHeight) / 2 + client.textRenderer.fontHeight - 1,
                            (client.window.scaledWidth + maxWidth) / 2 + 7,
                            (client.window.scaledHeight + info.size * client.textRenderer.fontHeight) / 2 + client.textRenderer.fontHeight + 1,
                            (30 + (50 * (sin(((System.currentTimeMillis() - inspectionStart) / 10000f) + 1f) / 2f).toInt()).coerceIn(0, 255) shl 24 or 0x00000000),
                            (30 + (50 * (sin(((System.currentTimeMillis() - inspectionStart) / 100 + 80) / 10f) + 1f) / 2f).toInt()).coerceIn(0, 255)  shl 24 or 0x00000000
                        )

                        matrices.popMatrix()

                        var offsetY = -client.textRenderer.fontHeight * info.size / 2
                        var i = 0
                        for (line in info) {
                            i++
                            val alpha = (140 + (90 * (sin(((System.currentTimeMillis() - inspectionStart) / 100 + 10*i) / 10f) + 1f) / 2f).toInt()).coerceIn(0, 255)

                            drawCtx.drawText(
                                client.textRenderer,
                                line,
                                (client.window.scaledWidth - client.textRenderer.getWidth(line)) / 2 - 1,
                                client.window.scaledHeight / 2 + offsetY + 10,
                                (alpha shl 24) or 0x00000000,
                                false
                            )

                            offsetY += client.textRenderer.fontHeight
                            drawCtx.drawText(
                                client.textRenderer,
                                line,
                                (client.window.scaledWidth - client.textRenderer.getWidth(line)) / 2,
                                client.window.scaledHeight / 2 + offsetY,
                                (alpha shl 24) or 0x00FFFFFF,
                                false
                            )
                        }
                    }
                }
            }
        }
    }
}