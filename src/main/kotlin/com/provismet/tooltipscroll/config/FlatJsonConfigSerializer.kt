package com.provismet.tooltipscroll.config

import net.ornithemc.osl.config.api.config.Config
import net.ornithemc.osl.config.api.config.option.Option
import net.ornithemc.osl.config.api.serdes.SerializationSettings
import net.ornithemc.osl.config.api.serdes.config.ConfigSerializer
import net.ornithemc.osl.config.api.serdes.config.option.JsonOptionSerializer
import net.ornithemc.osl.config.api.serdes.config.option.JsonOptionSerializers
import net.ornithemc.osl.core.api.json.JsonFile
import java.io.IOException

class FlatJsonConfigSerializer : ConfigSerializer<JsonFile> {
    override fun serialize(config: Config, settings: SerializationSettings, json: JsonFile) {
        json.use {
            it.write()

            for (group in config.groups) {
                for (option in group.options) {
                    it.writeName((config as OSLTooltipConfig).getJsonKey(option))
                    serializerFor(option).serialize(option, settings, it)
                }
            }
        }
    }

    override fun deserialize(config: Config, settings: SerializationSettings, json: JsonFile) {
        json.use {
            it.read()

            while (it.hasNext()) {
                val option = findOption(config, it.readName())

                if (option == null) {
                    it.skipValue()
                } else {
                    val serializer = serializerFor(option)
                    try {
                        serializer.deserialize(option, settings, it)
                    } catch (_: RuntimeException) {
                        // the reader throws on a value of the wrong type without consuming it
                        it.skipValue()
                    }
                }
            }
        }
    }

    private fun findOption(config: Config, name: String): Option? {
        for (group in config.groups) {
            for (option in group.options) {
                if ((config as OSLTooltipConfig).getJsonKey(option) == name) return option
            }
        }
        return null
    }

    private fun serializerFor(option: Option): JsonOptionSerializer<Option> =
        JsonOptionSerializers.get<Option>(option.javaClass)
            ?: throw IOException("don't know how to read or write option $option")
}
