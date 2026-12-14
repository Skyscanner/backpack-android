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

package net.skyscanner.backpack.compose.select.internal

import androidx.compose.foundation.background
import androidx.compose.foundation.focusable
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenu
import androidx.compose.material3.ExposedDropdownMenuAnchorType
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextOverflow
import net.skyscanner.backpack.compose.fieldset.BpkFieldStatus
import net.skyscanner.backpack.compose.fieldset.LocalFieldStatus
import net.skyscanner.backpack.compose.icon.BpkIcon
import net.skyscanner.backpack.compose.select.BpkDropDownWidth
import net.skyscanner.backpack.compose.text.BpkText
import net.skyscanner.backpack.compose.textfield.internal.BpkStaticFieldImpl
import net.skyscanner.backpack.compose.theme.BpkTheme
import net.skyscanner.backpack.compose.tokens.ArrowDown
import net.skyscanner.backpack.compose.tokens.BpkSpacing
import net.skyscanner.backpack.compose.utils.applyIf
import net.skyscanner.backpack.compose.utils.clickableWithRipple

private const val PIXEL_COUNT_100 = 100

@OptIn(ExperimentalMaterial3Api::class)
@Composable
@Suppress("ModifierNotUsedAtRoot")
internal fun BpkSelectImpl(
    options: List<String>,
    selectedIndex: Int?,
    placeholder: String,
    modifier: Modifier = Modifier,
    status: BpkFieldStatus = LocalFieldStatus.current,
    onSelectionChange: ((selectedIndex: Int) -> Unit)? = null,
    dropDownWidth: BpkDropDownWidth = BpkDropDownWidth.MaxWidth,
) {
    var expanded by remember { mutableStateOf(false) }
    val selectText = selectedIndex?.let { options.getOrNull(selectedIndex) } ?: ""
    val focusManager = LocalFocusManager.current
    val scrollState = rememberScrollState()
    var anchorHasFocus by remember { mutableStateOf(false) }

    LaunchedEffect(expanded, selectedIndex) {
        if (expanded && selectedIndex != null) {
            scrollState.scrollTo(selectedIndex * PIXEL_COUNT_100)
        }
    }
    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = !expanded },
    ) {
        BpkStaticFieldImpl(
            // BpkStaticFieldImpl is visual-only; the anchor needs a focus target for keyboard input.
            modifier = modifier
                .semantics(mergeDescendants = true) { role = Role.DropdownList }
                .onFocusChanged { anchorHasFocus = it.isFocused }
                .focusable(enabled = status != BpkFieldStatus.Disabled)
                .menuAnchor(
                    type = ExposedDropdownMenuAnchorType.PrimaryNotEditable,
                    enabled = status != BpkFieldStatus.Disabled,
                ),
            value = selectText,
            isFocused = status != BpkFieldStatus.Disabled && (expanded || anchorHasFocus),
            placeholder = placeholder,
            status = status,
            trailingIcon = BpkIcon.ArrowDown,
        )
        ExposedDropdownMenu(
            expanded = if (status != BpkFieldStatus.Disabled) expanded else false,
            onDismissRequest = {
                expanded = false
                focusManager.clearFocus()
            },
            scrollState = scrollState,
            modifier = Modifier
                .background(BpkTheme.colors.surfaceDefault)
                .applyIf(dropDownWidth == BpkDropDownWidth.MaxWidth) {
                    fillMaxWidth()
                },
            matchAnchorWidth = dropDownWidth == BpkDropDownWidth.MatchSelectWidth,
        ) {
            options.forEachIndexed { index, option ->
                val itemBackgroundColor =
                    if (index == selectedIndex) BpkTheme.colors.surfaceHighlight else BpkTheme.colors.surfaceDefault
                DropdownMenuItem(
                    modifier = Modifier
                        .height(BpkSpacing.Lg.times(2))
                        .background(itemBackgroundColor),
                    text = {
                        BpkText(
                            text = option,
                            color = BpkTheme.colors.textPrimary,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            style = BpkTheme.typography.label1,
                        )
                    },
                    onClick = {
                        expanded = false
                        focusManager.clearFocus()
                        if (index != selectedIndex) {
                            onSelectionChange?.let { it(index) }
                        }
                    },
                    contentPadding = ExposedDropdownMenuDefaults.ItemContentPadding,
                )
            }
        }
    }
}

@Composable
internal fun BpkSelectImpl(
    placeholder: String,
    text: String,
    modifier: Modifier = Modifier,
    status: BpkFieldStatus = LocalFieldStatus.current,
    onClick: (() -> Unit)? = null,
) {
    BpkStaticFieldImpl(
        modifier = if (status == BpkFieldStatus.Disabled) modifier else modifier.clickableWithRipple(
            bounded = true,
            role = Role.Button,
        ) {
            onClick?.let { it() }
        },
        value = text,
        placeholder = placeholder,
        status = status,
        trailingIcon = BpkIcon.ArrowDown,
    )
}
