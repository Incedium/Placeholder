package incedium.placeholder.client

import incedium.placeholder.client.PlaceholderClient.LOGGER
import incedium.placeholder.client.PlaceholderClient.font
import incedium.placeholder.client.PlaceholderClient.frameCounter
import incedium.placeholder.client.PlaceholderClient.tickCounter
import incedium.placeholder.registries.ModComponents

import net.fabricmc.fabric.api.client.item.v1.ItemTooltipCallback
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper
import net.minecraft.client.MinecraftClient
import net.minecraft.client.util.InputUtil
import net.minecraft.text.Style
import net.minecraft.text.StyleSpriteSource
import net.minecraft.text.Text
import net.minecraft.util.Colors
import net.minecraft.util.Identifier
import net.minecraft.util.math.ColorHelper
import kotlin.math.pow
import kotlin.times

object ItemToolTipEvent {
    var animTime = 0f
    var lastFrame = frameCounter
    var lastTick = tickCounter
    val ARROW_SEQ = "\uE000\uE001\uE002\uE003\uE004".split("(?<=.)\\B(?=.)".toRegex())
    val DEFAULT_FONT = StyleSpriteSource.Font(Identifier.ofVanilla("default"))

    fun init() {
        ItemTooltipCallback.EVENT.register { stack, context, type, texts ->
            val itemComponents = stack.components
            if (itemComponents != null && itemComponents.contains(ModComponents.INFO)) {
                val info = itemComponents.get(ModComponents.INFO)
                if (info != null) {
                    if ((lastTick + 1 != tickCounter) && (lastTick != tickCounter)) {
                        animTime = 0f
                    }
                    val increment = (tickCounter - lastTick) * 3f
                    if (InputUtil.isKeyPressed(MinecraftClient.getInstance().window, KeyBindingHelper.getBoundKeyOf(ModKeybinds.VIEW_INFO_KEY).code)) {
                        if (animTime < 10) animTime += increment
                        if (animTime > 10) animTime = 10f
                    } else {
                        if (animTime > 0) animTime -= increment
                        if (animTime < 0) animTime = 0f
                    }
                    val t = (animTime / 10).toDouble().pow(0.3).toFloat()
                    val mainColor = ColorHelper.lerp(t,Colors.WHITE, Colors.LIGHT_GRAY)
                    val accentColor = ColorHelper.lerp(t,0x6AFCFF, 0x4A9EBC)

                    texts.add(Text.literal(ARROW_SEQ[((ARROW_SEQ.size - 1) * (animTime / 10)).toInt()])
                        .setStyle(Style.EMPTY
                            .withFont(font("icons"))
                            .withColor(0x666666)
                        )
                        .append(Text.literal(" Hold ")
                            .setStyle(Style.EMPTY.withFont(DEFAULT_FONT))
                            .withColor(mainColor)
                        )
                        .append(Text.literal("[")
                            .setStyle(Style.EMPTY.withFont(DEFAULT_FONT))
                            .withColor(accentColor)
                        )
                        .append(Text.keybind("key.bonus.view_info")
                            .setStyle(Style.EMPTY.withFont(DEFAULT_FONT))
                            .withColor(accentColor)
                        )
                        .append(Text.literal("]")
                            .setStyle(Style.EMPTY.withFont(DEFAULT_FONT))
                            .withColor(accentColor)
                        )
                        .append(Text.literal(" to view")
                            .setStyle(Style.EMPTY.withFont(DEFAULT_FONT))
                            .withColor(mainColor)
                        )
                    )
                    var i = 0f
                    for (line in info) {
                        i++
                        if ((animTime / 7) >= (i / info.size)) {
                            texts.add(Text.literal(if (i.toInt() == info.size) ":" else "|")
                                .setStyle(Style.EMPTY.withFont(font("icons")))
                                .withColor(0x666666)
                                .append(
                                    Text.literal(" ")
                                        .setStyle(Style.EMPTY.withFont(DEFAULT_FONT))
                                        .withColor(Colors.WHITE)
                                )
                                .append(
                                    line.copy()
                                        .setStyle(Style.EMPTY.withFont(DEFAULT_FONT))
                                        .withColor(Colors.WHITE)
                                )
                            )
                        }
                    }
                }
            }
            lastFrame = frameCounter
            lastTick = tickCounter
        }
    }
}