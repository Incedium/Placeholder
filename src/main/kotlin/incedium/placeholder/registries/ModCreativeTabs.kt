package incedium.placeholder.registries

import incedium.placeholder.Placeholder.id
import net.minecraft.item.ItemGroup
import net.minecraft.item.ItemStack
import net.minecraft.registry.Registries
import net.minecraft.registry.Registry
import net.minecraft.text.Text

object ModCreativeTabs {
    val MAIN_TAB: ItemGroup = Registry.register(
        Registries.ITEM_GROUP,
        id("creative_tab"),
        ItemGroup.create(
            null,
            0
        )
            .displayName(Text.translatable("itemGroup.placeholder.creative_tab"))
            .icon { ItemStack(ModItems.MAGNIFYING_GLASS) }
            .entries { _, entries ->
                listOf(
                    ModItems.MAGNIFYING_GLASS,
                ).forEach(entries::add)
            }.build()
    )

    fun init() {}
}