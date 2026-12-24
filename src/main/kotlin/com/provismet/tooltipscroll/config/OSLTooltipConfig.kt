package com.provismet.tooltipscroll.config

import net.ornithemc.osl.config.api.ConfigScope
import net.ornithemc.osl.config.api.LoadingPhase
import net.ornithemc.osl.config.api.config.BaseConfig
import net.ornithemc.osl.config.api.config.option.BooleanOption
import net.ornithemc.osl.config.api.config.option.DoubleOption
import net.ornithemc.osl.config.api.config.option.IntegerOption
import net.ornithemc.osl.config.api.config.option.Option
import net.ornithemc.osl.config.api.serdes.FileSerializerType
import net.ornithemc.osl.config.api.serdes.SerializerTypes
import net.ornithemc.osl.config.api.serdes.config.ConfigSerializers
import net.ornithemc.osl.core.api.json.JsonFile

object OSLTooltipConfig : BaseConfig() {
    private val serializerType: FileSerializerType<JsonFile> =
        SerializerTypes.register("tooltipscroll_json", FileSerializerType { JsonFile(it) })

    private val jsonKeys = HashMap<Option, String>()

    val canScroll = option("canScroll", BooleanOption("entry.tooltipscroll.canscroll", "entrytooltip.tooltipscroll.canscroll", true))
    val useWASD = option("useWASD", BooleanOption("entry.tooltipscroll.usewasd", "entrytooltip.tooltipscroll.usewasd", false))
    val startOnTop = option("startOnTop", BooleanOption("entry.tooltipscroll.startontop", "entrytooltip.tooltipscroll.startontop", false))
    val resetOnUnlock = option("resetOnUnlock", BooleanOption("entry.tooltipscroll.resetonunlock", "entrytooltip.tooltipscroll.resetonunlock", true))
    val useLShift = option("useLShift", BooleanOption("entry.tooltipscroll.uselshift", "entrytooltip.tooltipscroll.uselshift", true))
    val invertXScroll = option("invertXScroll", BooleanOption("entry.tooltipscroll.invertxscroll", "entrytooltip.tooltipscroll.invertxscroll", false))
    val invertYScroll = option("invertYScroll", BooleanOption("entry.tooltipscroll.invertyscroll", "entrytooltip.tooltipscroll.invertyscroll", false))
    val matrixCompatibilityMode = option("matrixCompatibilityMode", BooleanOption("entry.tooltipscroll.matrix_compatibility", "entrytooltip.tooltipscroll.matrix_compatibility", false))

    val scrollSpeed = option("scrollSpeed", IntegerOption("entry.tooltipscroll.scrollspeed", "entrytooltip.tooltipscroll.scrollspeed", 10, RangeValidator(1, 50, 1)))
    val keyboardScrollSpeed = option("keyboardScrollSpeed", IntegerOption("entry.tooltipscroll.scrollspeedkeys", "entrytooltip.tooltipscroll.scrollspeedkeys", 5, RangeValidator(1, 25, 1)))
    val scrollSmoothness = option("scrollSmoothness", DoubleOption("entry.tooltipscroll.smoothness", "entrytooltip.tooltipscroll.smoothness", 0.25, RangeValidator(0.05, 1.0, 0.05)))

    init {
        ConfigSerializers.register(serializerType, FlatJsonConfigSerializer())
    }

    private fun <O : Option> option(jsonKey: String, option: O): O {
        jsonKeys[option] = jsonKey
        return option
    }

    fun getJsonKey(option: Option): String? = jsonKeys[option]

    override fun getNamespace(): String? = null

    override fun getName(): String = "tooltipscroll"

    override fun getSaveName(): String = "tooltipscroll.json"

    override fun getScope(): ConfigScope = ConfigScope.GLOBAL

    override fun getLoadingPhase(): LoadingPhase = LoadingPhase.START

    override fun getType(): FileSerializerType<*> = serializerType

    override fun getVersion(): Int = 1

    override fun init() {
        registerOptions(
            "category.tooltipscroll.general",
            canScroll, useWASD, startOnTop, resetOnUnlock, useLShift,
            invertXScroll, invertYScroll,
            scrollSpeed, keyboardScrollSpeed, scrollSmoothness, matrixCompatibilityMode,
        )
    }
}
