package incedium.placeholder

import net.fabricmc.api.ModInitializer
import net.minecraft.text.StyleSpriteSource
import net.minecraft.util.Identifier
import org.slf4j.LoggerFactory

object Placeholder : ModInitializer {
	const val MOD_ID: String = "placeholder"

	val LOGGER = LoggerFactory.getLogger(MOD_ID)

	override fun onInitialize() {
		ModRegisterer.init()

		LOGGER.info("Hello Fabric world!")
	}

	fun id(path: String): Identifier
		= Identifier.of(MOD_ID, path)
}
