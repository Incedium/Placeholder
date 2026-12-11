package incedium.placeholder.client

import incedium.placeholder.Placeholder.id
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper
import net.minecraft.client.option.KeyBinding
import net.minecraft.client.util.InputUtil
import org.lwjgl.glfw.GLFW

object ModKeybinds {

    lateinit var VIEW_INFO_KEY: KeyBinding

    fun init() {
        KeyBinding.Category.create(id("keybinds"))

        VIEW_INFO_KEY = KeyBindingHelper.registerKeyBinding(KeyBinding(
            "key.bonus.view_info",
            InputUtil.Type.KEYSYM,
            GLFW.GLFW_KEY_LEFT_ALT,
            KeyBinding.Category(id("keybinds"))
        ))
    }
}