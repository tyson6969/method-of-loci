package com.example.palace

const val DAY = 86_400_000L
private val GAPS = longArrayOf(0, 1, 3, 7, 14)

/** A card pinned to a spot in the room. x and y run from 0 to 1. */
data class Locus(
    val x: Float, val y: Float,
    val cue: String, val answer: String,
    val box: Int = 0, val due: Long = 0
) {
    fun review(remembered: Boolean, now: Long): Locus {
        val next = if (remembered) minOf(box + 1, GAPS.lastIndex) else 0
        return copy(box = next, due = now + GAPS[next] * DAY)
    }
}