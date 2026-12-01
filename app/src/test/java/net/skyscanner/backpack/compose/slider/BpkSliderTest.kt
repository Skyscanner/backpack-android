/*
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
 *
 */

package net.skyscanner.backpack.compose.slider

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.semantics.ProgressBarRangeInfo
import androidx.compose.ui.semantics.SemanticsActions
import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.test.SemanticsMatcher
import androidx.compose.ui.test.assertCountEquals
import androidx.compose.ui.test.assertRangeInfoEquals
import androidx.compose.ui.test.performSemanticsAction
import androidx.compose.ui.unit.dp
import net.skyscanner.backpack.BpkTestVariant
import net.skyscanner.backpack.Variants
import net.skyscanner.backpack.compose.BpkSnapshotTest
import net.skyscanner.backpack.demo.BackpackDemoTheme
import net.skyscanner.backpack.demo.compose.DefaultSliderSample
import net.skyscanner.backpack.demo.compose.RangeSliderSample
import net.skyscanner.backpack.demo.compose.RangeSliderWithLabelsSample
import org.junit.Assert.assertEquals
import org.junit.Test

class BpkSliderTest : BpkSnapshotTest() {

    @Test
    fun default() = snap(width = 200.dp) {
        DefaultSliderSample()
    }

    @Test
    @Variants(BpkTestVariant.Default, BpkTestVariant.Rtl)
    fun range() = snap(width = 200.dp) {
        RangeSliderSample()
    }

    @Test
    @Variants(BpkTestVariant.Default, BpkTestVariant.Rtl)
    fun rangeWithLabel() = snap(width = 200.dp) {
        RangeSliderWithLabelsSample()
    }

    @Test
    fun sliderReflectsControlledValuesAndConfiguration() {
        var value by mutableFloatStateOf(0.25f)
        var maxValue by mutableFloatStateOf(1f)
        var steps by mutableIntStateOf(0)
        var changes = 0
        var finished = 0
        composeTestRule.setContent {
            BackpackDemoTheme {
                BpkSlider(
                    value = value,
                    onValueChange = {
                        value = it
                        changes++
                    },
                    maxValue = maxValue,
                    steps = steps,
                    onValueChangeFinished = { finished++ },
                )
            }
        }
        val slider = composeTestRule.onNode(SemanticsMatcher.keyIsDefined(SemanticsProperties.ProgressBarRangeInfo))
        slider.assertRangeInfoEquals(ProgressBarRangeInfo(0.25f, 0f..1f))
        composeTestRule.runOnIdle {
            value = 15f
            maxValue = 20f
            steps = 3
        }
        slider.assertRangeInfoEquals(ProgressBarRangeInfo(15f, 0f..20f, steps = 3))
        composeTestRule.runOnIdle { assertEquals(0, changes) }
        slider.performSemanticsAction(SemanticsActions.SetProgress) { it(20f) }
        slider.assertRangeInfoEquals(ProgressBarRangeInfo(20f, 0f..20f, steps = 3))
        composeTestRule.runOnIdle {
            assertEquals(1, changes)
            assertEquals(1, finished)
        }
    }

    @Test
    fun rangeSliderReflectsDisjointControlledUpdatesAndAccessibilityActions() {
        var value by mutableStateOf(0.1f..0.2f)
        var changes = 0
        var finished = 0
        composeTestRule.setContent {
            BackpackDemoTheme {
                BpkRangeSlider(
                    value = value,
                    onValueChange = {
                        value = it
                        changes++
                    },
                    onValueChangeFinished = { finished++ },
                )
            }
        }
        assertRangeValues(0.1f, 0.2f)
        composeTestRule.runOnIdle { value = 0.7f..0.9f }
        assertRangeValues(0.7f, 0.9f)
        composeTestRule.runOnIdle { value = 0.1f..0.3f }
        assertRangeValues(0.1f, 0.3f)
        composeTestRule.runOnIdle { assertEquals(0, changes) }
        val thumbs = composeTestRule.onAllNodes(SemanticsMatcher.keyIsDefined(SemanticsProperties.ProgressBarRangeInfo))
        thumbs[0].performSemanticsAction(SemanticsActions.SetProgress) { it(0.15f) }
        thumbs[1].performSemanticsAction(SemanticsActions.SetProgress) { it(0.8f) }
        assertRangeValues(0.15f, 0.8f)
        composeTestRule.runOnIdle {
            assertEquals(2, changes)
            assertEquals(2, finished)
        }
    }

    private fun assertRangeValues(start: Float, end: Float) {
        val thumbs = composeTestRule.onAllNodes(SemanticsMatcher.keyIsDefined(SemanticsProperties.ProgressBarRangeInfo))
        thumbs.assertCountEquals(2)
        assertEquals(start, thumbs[0].fetchSemanticsNode().config[SemanticsProperties.ProgressBarRangeInfo].current, 0.0001f)
        assertEquals(end, thumbs[1].fetchSemanticsNode().config[SemanticsProperties.ProgressBarRangeInfo].current, 0.0001f)
    }
}
