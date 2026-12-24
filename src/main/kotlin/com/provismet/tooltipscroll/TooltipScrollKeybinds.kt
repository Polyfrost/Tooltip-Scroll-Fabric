package com.provismet.tooltipscroll

import net.minecraft.client.KeyMapping
import net.ornithemc.osl.keybinds.api.KeybindRegistry

object TooltipScrollKeybinds {
    private const val CATEGORY = "key.category.tooltipscroll.keys"

    @JvmField
    val moveUp: KeyMapping = KeybindRegistry.register("key.tooltipscroll.moveUp", 0, CATEGORY)

    @JvmField
    val moveDown: KeyMapping = KeybindRegistry.register("key.tooltipscroll.moveDown", 0, CATEGORY)

    @JvmField
    val reset: KeyMapping = KeybindRegistry.register("key.tooltipscroll.reset", 0, CATEGORY)

    @JvmField
    val horizontal: KeyMapping = KeybindRegistry.register("key.tooltipscroll.horizontal", 0, CATEGORY)

    // loads this object, which registers the keybinds
    fun init() = Unit
}
