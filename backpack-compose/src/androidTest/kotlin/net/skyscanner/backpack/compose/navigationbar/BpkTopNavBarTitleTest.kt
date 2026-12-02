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

package net.skyscanner.backpack.compose.navigationbar

import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.semantics.SemanticsActions
import androidx.compose.ui.semantics.getOrNull
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.text.TextLayoutResult
import androidx.compose.ui.unit.LayoutDirection
import net.skyscanner.backpack.compose.theme.BpkTheme
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

class BpkTopNavBarTitleTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun givenShortArabicTitle_whenExpandedInRtl_thenTitleIsNotEllipsized() {
        setContent(title = ARABIC_TITLE, layoutDirection = LayoutDirection.Rtl, status = TopNavBarStatus.Expanded)

        assertTitlesAreNotEllipsized(ARABIC_TITLE)
    }

    @Test
    fun givenShortArabicTitle_whenCollapsedInRtl_thenTitleIsNotEllipsized() {
        setContent(title = ARABIC_TITLE, layoutDirection = LayoutDirection.Rtl, status = TopNavBarStatus.Collapsed)

        assertTitlesAreNotEllipsized(ARABIC_TITLE)
    }

    @Test
    fun givenShortEnglishTitle_whenExpanded_thenTitleIsNotEllipsized() {
        setContent(title = ENGLISH_TITLE, layoutDirection = LayoutDirection.Ltr, status = TopNavBarStatus.Expanded)

        assertTitlesAreNotEllipsized(ENGLISH_TITLE)
    }

    private fun assertTitlesAreNotEllipsized(title: String) {
        val layouts = composeTestRule.onAllNodes(hasText(title), useUnmergedTree = true)
            .fetchSemanticsNodes()
            .mapNotNull { node ->
                val results = mutableListOf<TextLayoutResult>()
                node.config.getOrNull(SemanticsActions.GetTextLayoutResult)?.action?.invoke(results)
                results.firstOrNull()
            }
        assertTrue("Expected a text layout for the title '$title'", layouts.isNotEmpty())
        layouts.forEach { layout ->
            assertFalse("Title '$title' is ellipsized", layout.isLineEllipsized(0))
            assertFalse("Title '$title' overflows its width", layout.didOverflowWidth)
        }
    }

    private fun setContent(title: String, layoutDirection: LayoutDirection, status: TopNavBarStatus) {
        composeTestRule.setContent {
            BpkTheme {
                CompositionLocalProvider(LocalLayoutDirection provides layoutDirection) {
                    BpkTopNavBar(
                        state = rememberFixedTopAppBarState(status),
                        navIcon = NavIcon.Close(contentDescription = "Close", onClick = {}),
                        title = title,
                        style = NavBarStyle.SurfaceContrast,
                    )
                }
            }
        }
    }

    private companion object {
        const val ARABIC_TITLE = "ابحث عن رحلة"
        const val ENGLISH_TITLE = "Search flights"
    }
}
