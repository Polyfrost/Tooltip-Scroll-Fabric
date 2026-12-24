package com.provismet.tooltipscroll

import com.provismet.tooltipscroll.config.OSLTooltipConfig

object Options {
    @JvmStatic
    fun canScroll(): Boolean = OSLTooltipConfig.canScroll.get()

    @JvmStatic
    fun useWASD(): Boolean = OSLTooltipConfig.useWASD.get()

    @JvmStatic
    fun startOnTop(): Boolean = OSLTooltipConfig.startOnTop.get()

    @JvmStatic
    fun resetOnUnlock(): Boolean = OSLTooltipConfig.resetOnUnlock.get()

    @JvmStatic
    fun useLShift(): Boolean = OSLTooltipConfig.useLShift.get()

    @JvmStatic
    fun invertXScroll(): Boolean = OSLTooltipConfig.invertXScroll.get()

    @JvmStatic
    fun invertYScroll(): Boolean = OSLTooltipConfig.invertYScroll.get()

    @JvmStatic
    fun matrixMode(): Boolean = OSLTooltipConfig.matrixCompatibilityMode.get()

    @JvmStatic
    fun scrollSpeed(): Int = OSLTooltipConfig.scrollSpeed.get()

    @JvmStatic
    fun keyboardScrollSpeed(): Int = OSLTooltipConfig.keyboardScrollSpeed.get()

    @JvmStatic
    fun smoothness(): Double = OSLTooltipConfig.scrollSmoothness.get()
}
