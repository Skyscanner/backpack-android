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

package net.skyscanner.backpack.compose.navigationbar.internal

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.zIndex
import net.skyscanner.backpack.compose.icon.BpkIcon
import net.skyscanner.backpack.compose.icon.BpkIconSize
import net.skyscanner.backpack.compose.link.BpkLink
import net.skyscanner.backpack.compose.link.BpkLinkStyle
import net.skyscanner.backpack.compose.link.buildTextSegments
import net.skyscanner.backpack.compose.navigationbar.Action
import net.skyscanner.backpack.compose.navigationbar.IconAction
import net.skyscanner.backpack.compose.navigationbar.NavBarStyle
import net.skyscanner.backpack.compose.navigationbar.NavIcon
import net.skyscanner.backpack.compose.navigationbar.TextAction
import net.skyscanner.backpack.compose.navigationbar.TopNavBarState
import net.skyscanner.backpack.compose.navigationbar.asInternalState
import net.skyscanner.backpack.compose.text.BpkText
import net.skyscanner.backpack.compose.theme.BpkTheme
import net.skyscanner.backpack.compose.tokens.BpkDimension
import net.skyscanner.backpack.compose.tokens.NativeAndroidBack
import net.skyscanner.backpack.compose.tokens.NativeAndroidClose
import net.skyscanner.backpack.compose.utils.clickableWithRipple

@Composable
@OptIn(ExperimentalMaterial3Api::class)
internal fun BpkTopNavBarImpl(
    scrollBehavior: TopNavBarState,
    title: String,
    insets: WindowInsets?,
    navIcon: IconAction?,
    actions: List<Action>,
    style: NavBarStyle,
    modifier: Modifier = Modifier,
) {
    val internalState = scrollBehavior.asInternalState()
    val fraction = 1f - internalState.state.collapsedFraction

    val backgroundColor = when {
        fraction <= 0f -> when (style) {
            NavBarStyle.SurfaceContrast -> BpkTheme.colors.surfaceContrast
            NavBarStyle.CanvasContrast -> BpkTheme.colors.canvasContrast
            else -> BpkTheme.colors.surfaceDefault
        }

        else -> when (style) {
            NavBarStyle.OnImage -> Color.Transparent
            NavBarStyle.Default -> BpkTheme.colors.canvas
            NavBarStyle.SurfaceContrast -> BpkTheme.colors.surfaceContrast
            NavBarStyle.CanvasContrast -> BpkTheme.colors.canvasContrast
        }
    }

    val contentColor = when {
        fraction <= 0f -> when (style) {
            NavBarStyle.SurfaceContrast -> BpkTheme.colors.textOnDark
            else -> BpkTheme.colors.textPrimary
        }

        else -> when (style) {
            NavBarStyle.OnImage, NavBarStyle.SurfaceContrast -> BpkTheme.colors.textOnDark
            NavBarStyle.Default, NavBarStyle.CanvasContrast -> BpkTheme.colors.textPrimary
        }
    }

    val bpkLinkStyle = when {
        contentColor == BpkTheme.colors.textOnDark -> BpkLinkStyle.OnContrast
        else -> BpkLinkStyle.Default
    }

    val elevation = when {
        fraction <= 0f -> BpkDimension.Elevation.Sm
        else -> 0.dp
    }

    val zIndex = when {
        fraction <= 0f -> 1f
        else -> 0f
    }

    TwoRowsTopAppBar(
        backgroundColor = backgroundColor,
        contentColor = contentColor,
        elevation = animateDpAsState(targetValue = elevation, label = "NavBar elevation").value,
        title = {
            BpkText(
                text = title,
                maxLines = 1,
                style = BpkTheme.typography.heading2,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.fillMaxWidth().semantics { heading() },
            )
        },
        smallTitle = {
            BpkText(
                text = title,
                maxLines = 1,
                style = BpkTheme.typography.heading4,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.fillMaxWidth().semantics { heading() },
            )
        },
        modifier = modifier
            .zIndex(zIndex),
        navigationIcon = {
            if (navIcon != null) {
                IconAction(action = navIcon)
            }
        },
        actions = {
            actions.forEach { action ->
                when (action) {
                    is IconAction -> IconAction(action)
                    is TextAction -> TextAction(action, style = bpkLinkStyle)
                }
            }
        },
        scrollBehavior = internalState,
        windowInsets = insets ?: WindowInsets(0),
    )
}

@Composable
internal fun IconAction(action: IconAction, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .size(TopNavBarSizes.IconActionSize)
            .clickableWithRipple(bounded = false, role = Role.Button) { action.onClick() },
        contentAlignment = Alignment.Center,
    ) {
        BpkIcon(icon = action.icon, contentDescription = action.contentDescription, size = BpkIconSize.Large)
    }
}

@Composable
internal fun TextAction(action: TextAction, modifier: Modifier = Modifier, style: BpkLinkStyle = BpkLinkStyle.Default) {
    Box(
        modifier = modifier
            .fillMaxHeight()
            .padding(horizontal = BpkDimension.Spacing.Md)
            .clickableWithRipple(bounded = false, role = Role.Button) { action.onClick() },
        contentAlignment = Alignment.Center,
    ) {
        BpkLink(
            segments = buildTextSegments { link(action.text, "") },
            textStyle = BpkTheme.typography.heading5,
            style = style,
            onLinkClicked = { action.onClick() },
        )
    }
}

internal fun NavIcon.toAction(): IconAction? =
    when (this) {
        is NavIcon.Back -> IconAction(BpkIcon.NativeAndroidBack, contentDescription, onClick)
        is NavIcon.Close -> IconAction(BpkIcon.NativeAndroidClose, contentDescription, onClick)
        is NavIcon.None -> null
    }
