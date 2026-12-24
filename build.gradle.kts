plugins {
    id("org.polyfrost.mod")
    kotlin("jvm")
}

polyfrost {
    publishing {
        displayName = "Legacy {name} {version}"
        modrinth { optional("oneconfig") }
    }
}
