package incedium.placeholder.registries

import incedium.placeholder.Placeholder.id
import incedium.placeholder.items.MagnifyingGlass
import net.minecraft.item.Item
import net.minecraft.registry.Registries
import net.minecraft.registry.Registry
import net.minecraft.registry.RegistryKey
import net.minecraft.registry.RegistryKeys
import net.minecraft.text.MutableText
import net.minecraft.text.ObjectTextContent
import net.minecraft.text.Text
import net.minecraft.text.`object`.AtlasTextObjectContents
import net.minecraft.util.Identifier

object ModItems {
    private fun texts(vararg texts: String): List<Text> {
        return texts.asList().map { s -> Text.of(s) }
    }

    val MAGNIFYING_GLASS: MagnifyingGlass = Registry.register(
        Registries.ITEM,
        id("magnifying_glass"),
        MagnifyingGlass(
            Item.Settings().registryKey(
                RegistryKey.of(RegistryKeys.ITEM, id("magnifying_glass")))
                .maxCount(1)
                .component(ModComponents.INFO, texts(
                    "When used while holding an item in the", "the opposite hand, it inspects that item.",
                    "When used with an empty hand, it instead", "inspects the targeted block."
                ))
                .component(ModComponents.MAGNIFYING_INFO, listOf(MutableText.of(ObjectTextContent(AtlasTextObjectContents(Identifier.ofVanilla("items"), id("item/magnifying_glass"))))))
        )
    )

    fun init() {}
}