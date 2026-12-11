package incedium.placeholder.registries

import incedium.placeholder.Placeholder.id

import net.minecraft.component.ComponentType
import net.minecraft.network.codec.PacketCodecs
import net.minecraft.registry.Registries
import net.minecraft.registry.Registry
import net.minecraft.text.Text
import net.minecraft.text.TextCodecs

object ModComponents {

    val INFO: ComponentType<List<Text>> = Registry.register(
        Registries.DATA_COMPONENT_TYPE,
        id("info"),
        ComponentType.builder<List<Text>>()
            .codec(TextCodecs.CODEC.listOf())
            .packetCodec(
                PacketCodecs.collection(
                    ::ArrayList,
                    TextCodecs.PACKET_CODEC
                )
            )
            .build()
    )

    val MAGNIFYING_INFO: ComponentType<List<Text>> = Registry.register(
        Registries.DATA_COMPONENT_TYPE,
        id("magnifying_info"),
        ComponentType.builder<List<Text>>()
            .codec(TextCodecs.CODEC.listOf())
            .packetCodec(
                PacketCodecs.collection(
                    ::ArrayList,
                    TextCodecs.PACKET_CODEC
                )
            )
            .build()
    )

    fun init() {}
}