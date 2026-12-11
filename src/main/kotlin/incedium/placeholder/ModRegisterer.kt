package incedium.placeholder

import incedium.placeholder.registries.*

object ModRegisterer {
    fun init() {
        ModComponents.init()
        ModItems.init()
        ModCreativeTabs.init()
    }
}