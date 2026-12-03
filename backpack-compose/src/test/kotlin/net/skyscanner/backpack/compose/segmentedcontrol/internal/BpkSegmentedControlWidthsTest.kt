/**
 * Backpack for Android - Skyscanner's Design System
 *
 * Copyright 2018 - 2026 Skyscanner Ltd
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *   http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package net.skyscanner.backpack.compose.segmentedcontrol.internal

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class BpkSegmentedControlWidthsTest {

    @Test
    fun `given no buttons, when distributing, then returns no widths`() {
        assertEquals(emptyList<Int>(), distributeSegmentWidths(available = 300, needs = emptyList()))
    }

    @Test
    fun `given every need fits its equal share, when distributing, then widths are equal`() {
        val widths = distributeSegmentWidths(available = 300, needs = listOf(60, 90, 100))

        assertEquals(listOf(100, 100, 100), widths)
    }

    @Test
    fun `given equal widths do not divide evenly, when distributing, then widths still add up to the available width`() {
        val widths = distributeSegmentWidths(available = 301, needs = listOf(10, 10, 10))

        assertEquals(301, widths.sum())
        assertTrue(widths.max() - widths.min() <= 1)
    }

    @Test
    fun `given every label fits the slot it would get in equal widths, when distributing, then the equal widths are kept`() {
        val widths = distributeSegmentWidths(available = 11, needs = listOf(3, 3, 4))

        assertEquals(listOf(4, 3, 4), widths)
    }

    @Test
    fun `given one need exceeds its equal share but all fit together, when distributing, then every button gets its need`() {
        val needs = listOf(150, 100, 80)

        val widths = distributeSegmentWidths(available = 360, needs = needs)

        assertEquals(360, widths.sum())
        widths.forEachIndexed { index, width -> assertTrue(width >= needs[index]) }
        assertTrue(widths[0] > widths[1] && widths[1] > widths[2])
    }

    @Test
    fun `given needs cannot all fit and are equal, when distributing, then widths are equal`() {
        val widths = distributeSegmentWidths(available = 300, needs = listOf(200, 200, 200))

        assertEquals(listOf(100, 100, 100), widths)
    }

    @Test
    fun `given needs cannot all fit, when distributing, then labels that fit an equal share keep their full width`() {
        val widths = distributeSegmentWidths(available = 330, needs = listOf(300, 100, 100))

        assertEquals(listOf(130, 100, 100), widths)
    }

    @Test
    fun `given needs cannot all fit, when distributing, then the space freed by short labels is shared by the long ones`() {
        val widths = distributeSegmentWidths(available = 300, needs = listOf(400, 400, 40))

        assertEquals(listOf(130, 130, 40), widths)
    }

    @Test
    fun `given needs cannot all fit, when distributing, then widths always add up to the available width`() {
        val widths = distributeSegmentWidths(available = 301, needs = listOf(250, 190, 90, 60))

        assertEquals(301, widths.sum())
    }

    @Test
    fun `given a fractional share, when distributing, then a label that fits keeps its full width`() {
        val widths = distributeSegmentWidths(available = 101, needs = listOf(10, 99, 99))

        assertEquals(101, widths.sum())
        assertEquals(10, widths.first())
    }

    @Test
    fun `given any available width, when distributing, then a short label never loses width to rounding`() {
        (60..130).forEach { available ->
            val widths = distributeSegmentWidths(available = available, needs = listOf(10, 99, 99))

            assertEquals("available=$available", available, widths.sum())
            assertEquals("available=$available", 10, widths.first())
        }
    }

    @Test
    fun `given any needs and available width, when distributing, then widths add up to the available width`() {
        val failures = mutableListOf<String>()
        (1..5).forEach { count ->
            needsCombinations(count, maxNeed = 6).forEach { needs ->
                (0..30).forEach { available ->
                    val widths = distributeSegmentWidths(available, needs)
                    if (widths.sum() != available || widths.any { it < 0 }) {
                        failures += "available=$available needs=$needs widths=$widths"
                    }
                }
            }
        }
        assertTrue(failures.take(5).joinToString("\n") + "\n(${failures.size} failures)", failures.isEmpty())
    }

    @Test
    fun `given labels that fit together, when distributing, then no label gets less than it needs`() {
        forEveryCase { available, needs, widths ->
            if (needs.sum() <= available) {
                needs.indices.forEach { assertTrue("available=$available needs=$needs widths=$widths", widths[it] >= needs[it]) }
            }
        }
    }

    @Test
    fun `given labels that cannot all fit, when distributing, then a label that fits an equal share keeps its exact need`() {
        forEveryCase { available, needs, widths ->
            if (needs.sum() > available) {
                needs.indices.filter { needs[it] <= available / needs.size }.forEach {
                    assertEquals("available=$available needs=$needs widths=$widths", needs[it], widths[it])
                }
            }
        }
    }

    private fun forEveryCase(check: (available: Int, needs: List<Int>, widths: List<Int>) -> Unit) {
        (1..5).forEach { count ->
            needsCombinations(count, maxNeed = 6).forEach { needs ->
                (1..30).forEach { available -> check(available, needs, distributeSegmentWidths(available, needs)) }
            }
        }
    }

    private fun needsCombinations(count: Int, maxNeed: Int): Sequence<List<Int>> {
        val base = maxNeed + 1
        val total = (1..count).fold(1) { acc, _ -> acc * base }
        return (0 until total).asSequence().map { index ->
            var rest = index
            List(count) { (rest % base).also { rest /= base } }
        }
    }

    @Test
    fun `given a zero weight before weights that round up, when converting to widths, then widths still add up to the total`() {
        val widths = listOf(0f, 1f, 1f, 1f, 1f, 1f, 1f).toWidths(total = 3)

        assertEquals(3, widths.sum())
        assertTrue(widths.all { it >= 0 })
    }

    @Test
    fun `given no width is available, when distributing, then every button gets zero width`() {
        assertEquals(listOf(0, 0, 0), distributeSegmentWidths(available = 0, needs = listOf(120, 80, 60)))
    }

    @Test
    fun `given no width is available and a single button, when distributing, then it gets zero width`() {
        assertEquals(listOf(0), distributeSegmentWidths(available = 0, needs = listOf(120)))
    }

    @Test
    fun `given buttons with no need, when distributing, then the width is split equally`() {
        assertEquals(listOf(100, 100, 100), distributeSegmentWidths(available = 300, needs = listOf(0, 0, 0)))
    }

    @Test
    fun `given a single button, when distributing, then it gets the whole width`() {
        assertEquals(listOf(300), distributeSegmentWidths(available = 300, needs = listOf(500)))
    }
}
