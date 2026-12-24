package com.provismet.tooltipscroll

import org.apache.commons.lang3.mutable.MutableDouble
import org.lwjgl.input.Keyboard
import org.lwjgl.input.Mouse
import kotlin.math.floor

// OneConfig's mod toggle injects into this object's static methods by name
object ScrollTracker {
    private const val RELOCK_AT = 100L

    // render functions are called every frame, so the offset needs to be saved somewhere
    private var currentXOffset = 0.0
    private var currentYOffset = 0.0

    private var trueXOffset = 0.0
    private var trueYOffset = 0.0

    private var moved = false

    private var wheelConsumed = false

    // save the currently selected item's tooltip lines; scroll resets if the user hovers over a different item
    private var currentItem: List<String?>? = null

    private var unlockTime = System.currentTimeMillis()

    @JvmStatic
    fun update() {
        currentXOffset += (trueXOffset - currentXOffset) * Options.smoothness()
        currentYOffset += (trueYOffset - currentYOffset) * Options.smoothness()

        val up = TooltipScrollKeybinds.moveUp.keyCode
        val down = TooltipScrollKeybinds.moveDown.keyCode
        val reset = TooltipScrollKeybinds.reset.keyCode

        if (Options.useWASD()) {
            if (Keyboard.isKeyDown(Keyboard.KEY_W)) {
                scrollUp(Options.keyboardScrollSpeed())
            } else if (Keyboard.isKeyDown(Keyboard.KEY_S)) {
                scrollDown(Options.keyboardScrollSpeed())
            }

            if (Keyboard.isKeyDown(Keyboard.KEY_A)) {
                scrollLeft(Options.keyboardScrollSpeed())
            } else if (Keyboard.isKeyDown(Keyboard.KEY_D)) {
                scrollRight(Options.keyboardScrollSpeed())
            }
        }

        if (Keyboard.isKeyDown(up)) {
            if (isHorizontal()) {
                scrollLeft(Options.keyboardScrollSpeed())
            } else {
                scrollUp(Options.keyboardScrollSpeed())
            }
        } else if (Keyboard.isKeyDown(down)) {
            if (isHorizontal()) {
                scrollRight(Options.keyboardScrollSpeed())
            } else {
                scrollDown(Options.keyboardScrollSpeed())
            }
        } else if (Keyboard.isKeyDown(reset)) {
            reset()
        }
    }

    @JvmStatic
    fun getXOffset(): Int {
        val convenientInjectionPoint = MutableDouble(currentXOffset) // Other mods can inject here and manipulate this object for compatibility.
        val offset: Number = convenientInjectionPoint // MutableDouble's own toDouble() boxes
        return floor(offset.toDouble()).toInt()
    }

    @JvmStatic
    fun getYOffset(): Int {
        val convenientInjectionPoint = MutableDouble(currentYOffset) // Other mods can inject here and manipulate this object for compatibility.
        val offset: Number = convenientInjectionPoint // MutableDouble's own toDouble() boxes
        return floor(offset.toDouble()).toInt()
    }

    @JvmStatic
    fun setInitialYOffset(offset: Int) {
        trueYOffset += offset
        currentYOffset = trueYOffset
    }

    @JvmStatic
    fun scrollUp() = scrollUp(Options.scrollSpeed())

    @JvmStatic
    fun scrollUp(amount: Int) {
        if (!isLocked()) trueYOffset -= amount
        moved = true
    }

    @JvmStatic
    fun scrollDown() = scrollDown(Options.scrollSpeed())

    @JvmStatic
    fun scrollDown(amount: Int) {
        if (!isLocked()) trueYOffset += amount
        moved = true
    }

    @JvmStatic
    fun scrollLeft() = scrollLeft(Options.scrollSpeed())

    @JvmStatic
    fun scrollLeft(amount: Int) {
        if (!isLocked()) trueXOffset -= amount
        moved = true
    }

    @JvmStatic
    fun scrollRight() = scrollRight(Options.scrollSpeed())

    @JvmStatic
    fun scrollRight(amount: Int) {
        if (!isLocked()) trueXOffset += amount
        moved = true
    }

    private fun isHorizontal(): Boolean =
        Keyboard.isKeyDown(TooltipScrollKeybinds.horizontal.keyCode) ||
            (Options.useLShift() && Keyboard.isKeyDown(Keyboard.KEY_LSHIFT))

    private fun resetScroll() {
        currentXOffset = 0.0
        currentYOffset = 0.0
        trueXOffset = 0.0
        trueYOffset = 0.0
        moved = false
    }

    private fun isEqual(item1: List<String?>?, item2: List<String?>?): Boolean {
        if (item1 == null || item2 == null || item1.size != item2.size) return false

        for (i in 0 until item1.size) {
            if (item1[i] != item2[i]) return false
        }
        return true
    }

    private fun isLocked(): Boolean = System.currentTimeMillis() - unlockTime > RELOCK_AT

    // Reset the tracker to default values.
    @JvmStatic
    fun reset() {
        resetScroll()
        currentItem = null // Using null instead of just clearing the list because not all of Minecraft's Text Lists can be cleared for some reason and that can cause an error.
    }

    @JvmStatic
    fun setItem(item: List<String?>?) {
        if (!isEqual(currentItem, item)) {
            resetScroll()
            currentItem = item
        }
    }

    @JvmStatic
    fun unlock() {
        if (Options.resetOnUnlock() && isLocked()) {
            resetScroll()
        }
        unlockTime = System.currentTimeMillis()
    }

    @JvmStatic
    fun consumeWheel() {
        wheelConsumed = true
    }

    @JvmStatic
    fun handleScreenMouse(handleMouse: Runnable) {
        wheelConsumed = false
        handleMouse.run()

        val wheel = Mouse.getEventDWheel()
        if (wheel == 0 || wheelConsumed || !Options.canScroll()) return

        if (isHorizontal()) {
            if ((wheel > 0) != Options.invertXScroll()) scrollLeft() else scrollRight()
        } else {
            if ((wheel > 0) != Options.invertYScroll()) scrollUp() else scrollDown()
        }
    }

    @JvmStatic
    fun hasMoved(): Boolean = moved
}
