package com.provismet.tooltipscroll.config

import net.ornithemc.osl.config.api.serdes.SerializationSettings
import net.ornithemc.osl.core.api.json.JsonFile
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.BeforeAll
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.io.TempDir
import java.nio.file.Path
import kotlin.io.path.writeText

class FlatJsonConfigSerializerTest {
    @Test
    fun `a value of the wrong type keeps its default and the rest still loads`(@TempDir directory: Path) {
        for (invalid in listOf("\"fast\"", "true", "null", "[1]", "{\"a\": 1}")) {
            OSLTooltipConfig.resetAll()
            val file = directory.resolve("tooltipscroll.json")
            file.writeText("""{"canScroll": 1, "useWASD": true, "scrollSpeed": $invalid, "keyboardScrollSpeed": 7}""")

            FlatJsonConfigSerializer().deserialize(OSLTooltipConfig, SerializationSettings.forFile(), JsonFile(file))

            assertEquals(true, OSLTooltipConfig.canScroll.get(), invalid)
            assertEquals(true, OSLTooltipConfig.useWASD.get(), invalid)
            assertEquals(10, OSLTooltipConfig.scrollSpeed.get(), invalid)
            assertEquals(7, OSLTooltipConfig.keyboardScrollSpeed.get(), invalid)
        }
    }

    private companion object {
        @JvmStatic
        @BeforeAll
        fun loadConfig() {
            OSLTooltipConfig.init()
            OSLTooltipConfig.load()
        }
    }
}
