package incedium.placeholder.client

import incedium.placeholder.Placeholder.MOD_ID
import incedium.placeholder.Placeholder.id
import incedium.placeholder.registries.ModItems
import net.fabricmc.api.ClientModInitializer
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents
import net.minecraft.client.MinecraftClient
import net.minecraft.text.StyleSpriteSource
import org.slf4j.LoggerFactory

object PlaceholderClient : ClientModInitializer {
	val LOGGER = LoggerFactory.getLogger(MOD_ID)

	var frameCounter = 0
	var tickCounter = 0

	var isMagnifying = false

	override fun onInitializeClient() {
		ModKeybinds.init()
		ModHudElements.init()
		ItemToolTipEvent.init()

		ClientTickEvents.END_CLIENT_TICK.register { client ->
			tickCounter++

			if (MinecraftClient.getInstance().player != null) {
				val player = MinecraftClient.getInstance().player!!

				if (player.activeItem.isOf(ModItems.MAGNIFYING_GLASS)) {
					if (!isMagnifying) ModHeldItemRenderer.inspectionStart = System.currentTimeMillis()
					isMagnifying = true
				} else {
					isMagnifying = false
				}
			}
		}

		WorldRenderEvents.END_MAIN.register { world ->
			frameCounter++
		}
	}

	fun font(id: String): StyleSpriteSource {
		return StyleSpriteSource.Font(id(id))
	}
}