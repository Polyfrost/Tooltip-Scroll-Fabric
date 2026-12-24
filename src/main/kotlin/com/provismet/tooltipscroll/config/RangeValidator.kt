package com.provismet.tooltipscroll.config

import java.util.function.Predicate

// OneConfig reads the bounds through their getters to show a slider
class RangeValidator<T>(val min: T, val max: T, val step: T) : Predicate<T> where T : Number, T : Comparable<T> {
    override fun test(value: T): Boolean = value >= min && value <= max
}
