package com.example.palace

import org.junit.Assert.assertEquals
import org.junit.Test

class LocusTest {
    private val card = Locus(0f, 0f, "a", "b")

    @Test fun rememberingMovesUpABox() {
        val r = card.review(true, 0)
        assertEquals(1, r.box)
        assertEquals(DAY, r.due)
    }

    @Test fun forgettingResets() {
        assertEquals(0, card.copy(box = 3).review(false, 5).box)
    }
}