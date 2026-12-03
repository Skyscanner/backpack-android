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

package net.skyscanner.backpack.compose.cardlist.stack.internal

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.Layout
import androidx.compose.ui.layout.layout
import androidx.compose.ui.unit.Constraints
import androidx.compose.ui.unit.dp
import net.skyscanner.backpack.compose.button.BpkButton
import net.skyscanner.backpack.compose.button.BpkButtonIconPosition
import net.skyscanner.backpack.compose.button.BpkButtonType
import net.skyscanner.backpack.compose.cardlist.stack.BpkStackCardAccessoryStyle
import net.skyscanner.backpack.compose.icon.BpkIcon
import net.skyscanner.backpack.compose.sectionheader.BpkSectionHeader
import net.skyscanner.backpack.compose.sectionheader.BpkSectionHeaderButton
import net.skyscanner.backpack.compose.tokens.BpkSpacing
import net.skyscanner.backpack.compose.tokens.ChevronDown
import net.skyscanner.backpack.compose.tokens.ChevronUp
import net.skyscanner.backpack.compose.utils.isTablet

@Composable
internal fun BpkStackCardListImpl(
    title: String,
    description: String?,
    totalCount: Int,
    modifier: Modifier = Modifier,
    accessoryStyle: BpkStackCardAccessoryStyle? = null,
    headerButton: BpkSectionHeaderButton? = null,
    accessibilityHeaderTagEnabled: Boolean? = true,
    isInScrollableContainer: Boolean = false,
    useTwoColumnsWhenWide: Boolean = false,
    contentPadding: PaddingValues = PaddingValues(0.dp),
    controlsContent: (@Composable () -> Unit)? = null,
    emptyContent: (@Composable () -> Unit)? = null,
    content: @Composable ((Int) -> Unit),
) {
    var expanded by rememberSaveable { mutableStateOf(false) }
    var buttonTapped: () -> Unit = {
        expanded = !expanded
    }

    val targetCount = when (accessoryStyle) {
        is BpkStackCardAccessoryStyle.Expand -> {
            if (totalCount < 0 || accessoryStyle.collapsedCount < 0) {
                throw IllegalArgumentException("totalCount/collapsedCount cannot be negative")
            }
            val expandedCount = accessoryStyle.expandedCount ?: totalCount
            if (expandedCount < accessoryStyle.collapsedCount) {
                throw IllegalArgumentException("expandedCount cannot be smaller than collapsedCount")
            }
            if (expandedCount <= MINIMUM_EXPANDED_COUNT) {
                totalCount
            } else {
                if (expanded) expandedCount else accessoryStyle.collapsedCount
            }
        }

        else -> totalCount
    }

    val columnCount = if (useTwoColumnsWhenWide && isTablet()) 2 else 1
    val visibleEmptyContent = if (totalCount == 0) emptyContent else null

    if (isInScrollableContainer) {
        ExpandableColumn(
            expanded = expanded,
            onButtonTap = buttonTapped,
            title = title,
            description = description,
            headerButton = headerButton,
            accessibilityHeaderTagEnabled = accessibilityHeaderTagEnabled,
            accessoryStyle = accessoryStyle,
            totalCount = totalCount,
            targetCount = targetCount,
            columnCount = columnCount,
            contentPadding = contentPadding,
            controlsContent = controlsContent,
            emptyContent = visibleEmptyContent,
            content = content,
            modifier = modifier,
        )
    } else {
        ExpandableLazyColumn(
            isExpanded = expanded,
            onButtonTap = buttonTapped,
            title = title,
            description = description,
            headerButton = headerButton,
            accessibilityHeaderTagEnabled = accessibilityHeaderTagEnabled,
            totalCount = totalCount,
            targetCount = targetCount,
            columnCount = columnCount,
            contentPadding = contentPadding,
            controlsContent = controlsContent,
            emptyContent = visibleEmptyContent,
            accessoryStyle = accessoryStyle,
            content = content,
            modifier = modifier,
        )
    }
}

@Composable
private fun ExpandableColumn(
    expanded: Boolean,
    onButtonTap: () -> Unit,
    title: String,
    description: String?,
    headerButton: BpkSectionHeaderButton?,
    accessibilityHeaderTagEnabled: Boolean?,
    accessoryStyle: BpkStackCardAccessoryStyle?,
    totalCount: Int,
    targetCount: Int,
    columnCount: Int,
    contentPadding: PaddingValues,
    controlsContent: (@Composable () -> Unit)?,
    emptyContent: (@Composable () -> Unit)?,
    modifier: Modifier = Modifier,
    content: @Composable (Int) -> Unit,
) {
    Column(
        modifier = modifier
            .animateContentSize()
            .padding(contentPadding),
        verticalArrangement = Arrangement.spacedBy(BpkSpacing.Base),
    ) {
        BpkSectionHeader(
            title = title,
            description = description,
            modifier = Modifier,
            button = headerButton,
            accessibilityHeaderTagEnabled = accessibilityHeaderTagEnabled,
        )

        controlsContent?.let { slot ->
            Box(Modifier.extendThroughHorizontalPadding(contentPadding).fillMaxWidth()) { slot() }
        }
        if (emptyContent != null) {
            Box(Modifier.fillMaxWidth()) { emptyContent() }
        } else {
            StackCards(targetCount = targetCount, columnCount = columnCount, content = content)
        }

        accessoryStyle?.takeIf { emptyContent == null }?.let {
            when (it) {
                is BpkStackCardAccessoryStyle.Expand -> {
                    val expandedCount = it.expandedCount ?: totalCount
                    if (expandedCount > MINIMUM_EXPANDED_COUNT) {

                        BpkButton(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(bottom = BpkSpacing.Base),
                            text = if (expanded) it.collapsedText else it.expandText,
                            icon = if (expanded) BpkIcon.ChevronUp else BpkIcon.ChevronDown,
                            position = BpkButtonIconPosition.End,
                            type = BpkButtonType.Link,
                            onClick = {
                                onButtonTap()
                                it.onExpansionChange?.invoke(expanded)
                            },
                        )
                    }
                }

                is BpkStackCardAccessoryStyle.Button -> {
                    if (headerButton == null) {
                        BpkButton(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(bottom = BpkSpacing.Base),
                            text = it.title,
                            type = BpkButtonType.Primary,
                            position = BpkButtonIconPosition.End,
                            icon = it.icon,
                            onClick = it.onClick,
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ExpandableLazyColumn(
    isExpanded: Boolean,
    onButtonTap: () -> Unit,
    title: String,
    description: String?,
    headerButton: BpkSectionHeaderButton?,
    accessibilityHeaderTagEnabled: Boolean?,
    totalCount: Int,
    targetCount: Int,
    accessoryStyle: BpkStackCardAccessoryStyle?,
    columnCount: Int,
    contentPadding: PaddingValues,
    controlsContent: (@Composable () -> Unit)?,
    emptyContent: (@Composable () -> Unit)?,
    modifier: Modifier = Modifier,
    content: @Composable ((Int) -> Unit),
) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(columnCount),
        modifier = modifier,
        contentPadding = contentPadding,
        verticalArrangement = Arrangement.spacedBy(BpkSpacing.Base),
        horizontalArrangement = Arrangement.spacedBy(BpkSpacing.Base),
    ) {
        item(span = { GridItemSpan(maxLineSpan) }) {
            BpkSectionHeader(
                title = title,
                description = description,
                modifier = Modifier,
                button = headerButton,
                accessibilityHeaderTagEnabled = accessibilityHeaderTagEnabled,
            )
        }

        controlsContent?.let { slot ->
            item(span = { GridItemSpan(maxLineSpan) }) {
                Box(
                    Modifier
                        .animateItem()
                        .extendThroughHorizontalPadding(contentPadding)
                        .fillMaxWidth(),
                ) { slot() }
            }
        }
        if (emptyContent != null) {
            item(span = { GridItemSpan(maxLineSpan) }) {
                Box(Modifier.fillMaxWidth().animateItem()) { emptyContent() }
            }
        } else {
            items(targetCount, key = { "card-$it" }) {
                Box(Modifier.animateItem()) {
                    content(it)
                }
            }
        }

        accessoryStyle?.takeIf { emptyContent == null }?.let {
            when (it) {
                is BpkStackCardAccessoryStyle.Expand -> {
                    val expandedCount = it.expandedCount ?: totalCount
                    if (expandedCount > MINIMUM_EXPANDED_COUNT) {
                        item(it.expandText, span = { GridItemSpan(maxLineSpan) }) {
                            BpkButton(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(bottom = BpkSpacing.Base)
                                    .animateItem(),
                                text = if (isExpanded) it.collapsedText else it.expandText,
                                icon = if (isExpanded) BpkIcon.ChevronUp else BpkIcon.ChevronDown,
                                position = BpkButtonIconPosition.End,
                                type = BpkButtonType.Link,
                                onClick = {
                                    onButtonTap()
                                    it.onExpansionChange?.invoke(isExpanded)
                                },
                            )
                        }
                    }
                }

                is BpkStackCardAccessoryStyle.Button -> {
                    if (headerButton == null) {
                        item(it.title, span = { GridItemSpan(maxLineSpan) }) {
                            BpkButton(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(bottom = BpkSpacing.Base)
                                    .animateItem(),
                                text = it.title,
                                type = BpkButtonType.Primary,
                                position = BpkButtonIconPosition.End,
                                icon = it.icon,
                                onClick = it.onClick,
                            )
                        }
                    }
                }
            }
        }
    }
}

/**
 * Lays the cards out in [columnCount] equal-width columns. Every card is always emitted the same way,
 * so changing [columnCount] only re-measures the cards and keeps their state.
 */
@Composable
private fun StackCards(targetCount: Int, columnCount: Int, content: @Composable (Int) -> Unit) {
    Layout(
        modifier = Modifier.animateContentSize(),
        content = {
            for (index in 0 until targetCount) {
                Box { content(index) }
            }
        },
    ) { measurables, constraints ->
        val spacing = BpkSpacing.Base.roundToPx()
        val fixedColumnWidth = if (constraints.hasBoundedWidth) {
            ((constraints.maxWidth - spacing * (columnCount - 1)) / columnCount).coerceAtLeast(0)
        } else {
            null
        }
        val cardConstraints = fixedColumnWidth?.let {
            Constraints(minWidth = it, maxWidth = it, maxHeight = constraints.maxHeight)
        } ?: constraints.copy(minWidth = 0, minHeight = 0)
        val placeables = measurables.map { it.measure(cardConstraints) }
        val columnWidth = fixedColumnWidth ?: placeables.maxOfOrNull { it.width } ?: 0
        val rows = placeables.chunked(columnCount)
        val rowHeights = rows.map { row -> row.maxOf { it.height } }
        val height = rowHeights.sum() + spacing * (rows.size - 1).coerceAtLeast(0)
        val width = if (constraints.hasBoundedWidth) {
            constraints.maxWidth
        } else {
            columnWidth * columnCount + spacing * (columnCount - 1)
        }

        layout(width, height.coerceIn(constraints.minHeight, constraints.maxHeight)) {
            var y = 0
            rows.forEachIndexed { rowIndex, row ->
                row.forEachIndexed { columnIndex, placeable ->
                    placeable.placeRelative(columnIndex * (columnWidth + spacing), y)
                }
                y += rowHeights[rowIndex] + spacing
            }
        }
    }
}

/**
 * Widens the content to cover the horizontal [padding] around it, so scrolling content such as a
 * chip rail can scroll to the list's edges. The content is responsible for its own inset.
 */
private fun Modifier.extendThroughHorizontalPadding(
    padding: PaddingValues,
): Modifier = layout { measurable, constraints ->
    val start = padding.calculateStartPadding(layoutDirection).roundToPx()
    val end = padding.calculateEndPadding(layoutDirection).roundToPx()
    if (!constraints.hasBoundedWidth || start + end == 0) {
        val placeable = measurable.measure(constraints)
        layout(placeable.width, placeable.height) { placeable.place(0, 0) }
    } else {
        val width = constraints.maxWidth + start + end
        val placeable = measurable.measure(constraints.copy(minWidth = width, maxWidth = width))
        layout(constraints.maxWidth, placeable.height) { placeable.placeRelative(-start, 0) }
    }
}

internal const val MINIMUM_EXPANDED_COUNT = 2
