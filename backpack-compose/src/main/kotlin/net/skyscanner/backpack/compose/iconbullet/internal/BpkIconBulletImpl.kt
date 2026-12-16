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
 */

package net.skyscanner.backpack.compose.iconbullet.internal

import androidx.annotation.DrawableRes
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import net.skyscanner.backpack.compose.icon.BpkIcon
import net.skyscanner.backpack.compose.iconbullet.BpkIconBulletSize
import net.skyscanner.backpack.compose.iconbullet.BpkIconBulletType
import net.skyscanner.backpack.compose.theme.BpkTheme

@Composable
internal fun BpkIconBulletImpl(
    icon: BpkIcon,
    size: BpkIconBulletSize,
    type: BpkIconBulletType,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .size(size.containerSize)
            .background(color = type.backgroundColor, shape = CircleShape),
        contentAlignment = Alignment.Center,
    ) {
        Icon(
            painter = painterResource(id = icon.drawableFor(size)),
            contentDescription = null,
            tint = type.contentColor,
            modifier = Modifier.size(size.iconSize),
        )
    }
}

private val BpkIconBulletSize.containerSize: Dp
    get() = when (this) {
        BpkIconBulletSize.ExtraSmall -> 16.dp
        BpkIconBulletSize.Small -> 24.dp
        BpkIconBulletSize.Medium -> 32.dp
        BpkIconBulletSize.Large -> 48.dp
    }

private val BpkIconBulletSize.iconSize: Dp
    get() = containerSize / 2

@DrawableRes
private fun BpkIcon.drawableFor(size: BpkIconBulletSize): Int =
    when (size) {
        BpkIconBulletSize.ExtraSmall, BpkIconBulletSize.Small, BpkIconBulletSize.Medium -> small
        BpkIconBulletSize.Large -> large
    }

private val BpkIconBulletType.backgroundColor: Color
    @Composable
    get() = when (this) {
        BpkIconBulletType.Default -> BpkTheme.colors.surfaceDefault
        BpkIconBulletType.Loyalty -> BpkTheme.colors.statusLoyaltySpot
        BpkIconBulletType.Strong -> BpkTheme.colors.corePrimary
        BpkIconBulletType.Brand -> BpkTheme.colors.coreAccent
    }

private val BpkIconBulletType.contentColor: Color
    @Composable
    get() = when (this) {
        BpkIconBulletType.Default -> BpkTheme.colors.textPrimary
        BpkIconBulletType.Loyalty -> BpkTheme.colors.textOnLight
        BpkIconBulletType.Strong -> BpkTheme.colors.textOnDark
        BpkIconBulletType.Brand -> BpkTheme.colors.textPrimaryInverse
    }
