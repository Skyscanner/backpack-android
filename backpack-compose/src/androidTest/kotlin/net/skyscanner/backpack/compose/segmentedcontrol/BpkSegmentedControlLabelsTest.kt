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

package net.skyscanner.backpack.compose.segmentedcontrol

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.width
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.layout.boundsInRoot
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.SemanticsActions
import androidx.compose.ui.semantics.getOrNull
import androidx.compose.ui.test.getUnclippedBoundsInRoot
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.isSelectable
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.text.TextLayoutResult
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.width
import net.skyscanner.backpack.compose.theme.BpkTheme
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

class BpkSegmentedControlLabelsTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun givenLabelsThatDoNotFitEqualWidths_whenShown_thenNoLabelIsEllipsized() {
        setContent(GERMAN_LABELS)

        GERMAN_LABELS.forEach { assertLabelIsNotEllipsized(it) }
    }

    @Test
    fun givenLabelsThatFitEqualWidths_whenShown_thenButtonsHaveEqualWidths() {
        setContent(ENGLISH_LABELS)

        val widths = ENGLISH_LABELS.map { buttonWidth(it) }
        widths.forEach { assertEquals(widths.first().value, it.value, WIDTH_TOLERANCE_DP) }
    }

    @Test
    fun givenLabelsThatDoNotFitEqualWidths_whenShown_thenLongestLabelGetsTheMostWidth() {
        setContent(GERMAN_LABELS)

        val widths = GERMAN_LABELS.map { buttonWidth(it) }
        assertTrue(widths.first() > widths[1])
        assertTrue(widths.first() > widths[2])
    }

    @Test
    fun givenLabelsThatCannotAllFit_whenShown_thenButtonsStillSpanTheWholeControl() {
        setContent(VERY_LONG_LABELS, width = NARROW_WIDTH)

        val control = composeTestRule.onNodeWithTag(CONTROL_TAG).fetchSemanticsNode().boundsInRoot
        val first = buttonBounds(VERY_LONG_LABELS.first())
        val last = buttonBounds(VERY_LONG_LABELS.last())
        assertEquals(control.left, first.left, PIXEL_TOLERANCE)
        assertEquals(control.right, last.right, PIXEL_TOLERANCE)
    }

    @Test
    fun givenOneLabelThatCannotFit_whenShown_thenOnlyThatLabelIsEllipsized() {
        setContent(ONE_VERY_LONG_LABEL)

        assertTrue(isLabelEllipsized(ONE_VERY_LONG_LABEL.first()))
        assertFalse(isLabelEllipsized(ONE_VERY_LONG_LABEL[1]))
        assertFalse(isLabelEllipsized(ONE_VERY_LONG_LABEL[2]))
    }

    private fun buttonBounds(label: String): Rect =
        composeTestRule.onNode(hasText(label) and isSelectable()).fetchSemanticsNode().boundsInRoot

    private fun buttonWidth(label: String): Dp =
        composeTestRule.onNode(hasText(label) and isSelectable()).getUnclippedBoundsInRoot().width

    private fun assertLabelIsNotEllipsized(label: String) {
        assertFalse("'$label' is ellipsized", isLabelEllipsized(label))
    }

    private fun isLabelEllipsized(label: String): Boolean {
        val layout = composeTestRule.onAllNodes(hasText(label), useUnmergedTree = true)
            .fetchSemanticsNodes()
            .firstNotNullOfOrNull { node ->
                val results = mutableListOf<TextLayoutResult>()
                node.config.getOrNull(SemanticsActions.GetTextLayoutResult)?.action?.invoke(results)
                results.firstOrNull()
            }
        return checkNotNull(layout) { "Expected a text layout for the label '$label'" }.isLineEllipsized(0)
    }

    private fun setContent(labels: List<String>, width: Dp = CONTROL_WIDTH) {
        composeTestRule.setContent {
            BpkTheme {
                Box(modifier = Modifier.width(width)) {
                    BpkSegmentedControl(
                        modifier = Modifier.testTag(CONTROL_TAG),
                        buttonContents = labels,
                        onItemClick = {},
                        selectedIndex = 0,
                        type = BpkSegmentedControlStyle.SurfaceContrast,
                    )
                }
            }
        }
    }

    private companion object {
        val CONTROL_WIDTH = 343.dp
        val NARROW_WIDTH = 240.dp
        const val WIDTH_TOLERANCE_DP = 1f
        const val PIXEL_TOLERANCE = 1f
        const val CONTROL_TAG = "segmentedControl"
        val GERMAN_LABELS = listOf("Hin- und Rückflug", "Nur Hinflug", "Gabelflug")
        val ENGLISH_LABELS = listOf("Return", "One way", "Multi-city")
        val ONE_VERY_LONG_LABEL = listOf("Eine sehr lange Beschriftung die nicht passt", "Hinflug", "Gabelflug")
        val VERY_LONG_LABELS = listOf("Hin- und Rückflug buchen", "Nur Hinflug buchen", "Gabelflug buchen")
    }
}
