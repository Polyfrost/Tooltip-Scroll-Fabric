package com.provismet.tooltipscroll

import com.provismet.tooltipscroll.config.OSLTooltipConfig
import net.ornithemc.osl.config.api.ConfigManager
import net.ornithemc.osl.entrypoints.api.client.ClientModInitializer
import net.ornithemc.osl.keybinds.api.KeybindEvents

class TooltipScrollClient : ClientModInitializer {
    override fun initClient() {
        ConfigManager.register(OSLTooltipConfig)
        // a method reference would load the object, and so register its keybinds, before the event
        KeybindEvents.REGISTER_KEYBINDS.register { TooltipScrollKeybinds.init() }
    }
}
