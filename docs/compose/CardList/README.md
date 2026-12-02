# CardList

[![Maven Central](https://img.shields.io/maven-central/v/net.skyscanner.backpack/backpack-compose)](https://search.maven.org/artifact/net.skyscanner.backpack/backpack-compose)
[![Class reference](https://img.shields.io/badge/Class%20reference-Android-blue)](https://backpack.github.io/android/backpack-compose/net.skyscanner.backpack.compose.cardlist)
[![Source code](https://img.shields.io/badge/Source%20code-GitHub-lightgrey)](https://github.com/Skyscanner/backpack-android/tree/main/backpack-compose/src/main/kotlin/net/skyscanner/backpack/compose/cardlist)

## Rail

| Day                                                                                                                                                              | Night                                                                                                                                                                           |
|------------------------------------------------------------------------------------------------------------------------------------------------------------------|---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| <img src="https://raw.githubusercontent.com/Skyscanner/backpack-android/main/docs/compose/CardList/screenshots/rail.png" alt="CardList component" width="375" /> | <img src="https://raw.githubusercontent.com/Skyscanner/backpack-android/main/docs/compose/CardList/screenshots/rail_dm.png" alt="CardList component - dark mode" width="375" /> |

## Rail with section header button

| Day                                                                                                                                                                                | Night                                                                                                                                                                                             |
|------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| <img src="https://raw.githubusercontent.com/Skyscanner/backpack-android/main/docs/compose/CardList/screenshots/rail-with-headerbutton.png" alt="CardList component" width="375" /> | <img src="https://raw.githubusercontent.com/Skyscanner/backpack-android/main/docs/compose/CardList/screenshots/rail-with-headerbutton_dm.png" alt="CardList component - dark mode" width="375" /> |

## Stack

| Day                                                                                                                                                               | Night                                                                                                                                                                            |
|-------------------------------------------------------------------------------------------------------------------------------------------------------------------|----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| <img src="https://raw.githubusercontent.com/Skyscanner/backpack-android/main/docs/compose/CardList/screenshots/stack.png" alt="CardList component" width="375" /> | <img src="https://raw.githubusercontent.com/Skyscanner/backpack-android/main/docs/compose/CardList/screenshots/stack_dm.png" alt="CardList component - dark mode" width="375" /> |

## Stack with expand accessory

| Day                                                                                                                                                                                     | Night                                                                                                                                                                                                  |
|-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| <img src="https://raw.githubusercontent.com/Skyscanner/backpack-android/main/docs/compose/CardList/screenshots/stack-with-expand-accessory.png" alt="CardList component" width="375" /> | <img src="https://raw.githubusercontent.com/Skyscanner/backpack-android/main/docs/compose/CardList/screenshots/stack-with-expand-accessory_dm.png" alt="CardList component - dark mode" width="375" /> |

## Stack with button accessory

| Day                                                                                                                                                                                     | Night                                                                                                                                                                                                  |
|-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| <img src="https://raw.githubusercontent.com/Skyscanner/backpack-android/main/docs/compose/CardList/screenshots/stack-with-button-accessory.png" alt="CardList component" width="375" /> | <img src="https://raw.githubusercontent.com/Skyscanner/backpack-android/main/docs/compose/CardList/screenshots/stack-with-button-accessory_dm.png" alt="CardList component - dark mode" width="375" /> |

## Stack with expand accessory and section header button

| Day                                                                                                                                                                                                               | Night                                                                                                                                                                                                                            |
|-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| <img src="https://raw.githubusercontent.com/Skyscanner/backpack-android/main/docs/compose/CardList/screenshots/stack-with-expand-accessory-and-section-header-button.png" alt="CardList component" width="375" /> | <img src="https://raw.githubusercontent.com/Skyscanner/backpack-android/main/docs/compose/CardList/screenshots/stack-with-expand-accessory-and-section-header-button_dm.png" alt="CardList component - dark mode" width="375" /> |

## Stack with button accessory and section header button

| Day                                                                                                                                                                                                               | Night                                                                                                                                                                                                                            |
|-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| <img src="https://raw.githubusercontent.com/Skyscanner/backpack-android/main/docs/compose/CardList/screenshots/stack-with-button-accessory-and-section-header-button.png" alt="CardList component" width="375" /> | <img src="https://raw.githubusercontent.com/Skyscanner/backpack-android/main/docs/compose/CardList/screenshots/stack-with-button-accessory-and-section-header-button_dm.png" alt="CardList component - dark mode" width="375" /> |

## Stack with controls content, empty content and two columns when wide

| Day                                                                                                                                                                                            | Night                                                                                                                                                                                                         |
|------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| <img src="https://raw.githubusercontent.com/Skyscanner/backpack-android/main/docs/compose/CardList/screenshots/stack---chips-and-adaptive-columns.png" alt="CardList component" width="375" /> | <img src="https://raw.githubusercontent.com/Skyscanner/backpack-android/main/docs/compose/CardList/screenshots/stack---chips-and-adaptive-columns_dm.png" alt="CardList component - dark mode" width="375" /> |


## Installation

Backpack Compose is available through [Maven Central](https://search.maven.org/artifact/net.skyscanner.backpack/backpack-compose). Check the main [Readme](https://github.com/skyscanner/backpack-android#installation) for a complete installation guide.

## Usage

Example of a CardList:

## Rail

* `AccessibilityHeaderTagEnabled`: Used to disable `Heading()` accessibility tag from internal `BpkSectionHeader` - Optional, true by default.

```Kotlin
import androidx.annotation.StringRes
import net.skyscanner.backpack.compose.cardlist.rail.BpkRailCardList

BpkRailCardList(
    title = stringResource(R.string.card_list_title),
    description = stringResource(R.string.card_list_description),
    totalCards = 3) { index ->
    // content
}
```

## Rail with section header button

```Kotlin
import androidx.annotation.StringRes
import net.skyscanner.backpack.compose.cardlist.rail.BpkRailCardList
import net.skyscanner.backpack.compose.sectionheader.BpkSectionHeaderButton

private const val INITIALLY_SHOWN_CARDS = 12

BpkRailCardList(
    title = stringResource(R.string.card_list_title),
    description = stringResource(R.string.card_list_description),
    totalCards = 3,
    headerButton = BpkSectionHeaderButton(
        text = stringResource(R.string.card_list_header_button_text),
        onClick = {},
    )) { index ->
    // content
}
```

## Stack

* `AccessibilityHeaderTagEnabled`: Used to disable `Heading()` accessibility tag from internal `BpkSectionHeader` - Optional, true by default.

```Kotlin
import androidx.annotation.StringRes
import net.skyscanner.backpack.compose.cardlist.stack.BpkStackCardList

BpkStackCardList(
    title = stringResource(R.string.card_list_title),
    description = stringResource(R.string.card_list_description),
    totalCount = 3,
) { index ->
    // content
}
```

## Stack with expand accessory

```Kotlin
import androidx.annotation.StringRes
import net.skyscanner.backpack.compose.cardlist.stack.BpkStackCardList
import net.skyscanner.backpack.compose.cardlist.stack.BpkStackCardAccessoryStyle

BpkStackCardList(
    title = stringResource(R.string.card_list_title),
    description = stringResource(R.string.card_list_description),
    totalCount = 5,
    accessoryStyle = BpkStackCardAccessoryStyle.Expand(
        expandText = stringResource(R.string.card_list_show_more),
        collapsedText = stringResource(R.string.card_list_show_less),
        collapsedCount = 2,
    ),
) { index ->
    // content
}
```

## Stack with button accessory

```Kotlin
import androidx.annotation.StringRes
import net.skyscanner.backpack.compose.cardlist.stack.BpkStackCardList
import net.skyscanner.backpack.compose.cardlist.stack.BpkStackCardAccessoryStyle

BpkStackCardList(
    title = stringResource(R.string.card_list_title),
    description = stringResource(R.string.card_list_description),
    totalCount = 5,
    accessoryStyle = BpkStackCardAccessoryStyle.Button(
        title = stringResource(R.string.card_list_add_item),
        icon = BpkIcon.AddCircle,
        onClick = {},
    )
) { index ->
    // content
}
```

## Stack with expand accessory and section header button

```Kotlin
import androidx.annotation.StringRes
import net.skyscanner.backpack.compose.cardlist.stack.BpkStackCardList
import net.skyscanner.backpack.compose.cardlist.stack.BpkStackCardAccessoryStyle
import net.skyscanner.backpack.compose.sectionheader.BpkSectionHeaderButton

BpkStackCardList(
    title = stringResource(R.string.card_list_title),
    description = stringResource(R.string.card_list_description),
    totalCount = 5,
    accessoryStyle = BpkStackCardAccessoryStyle.Expand(
        expandText = stringResource(R.string.card_list_show_more),
        collapsedText = stringResource(R.string.card_list_show_less),
        collapsedCount = 2,
    ),
    headerButton = BpkSectionHeaderButton(
        text = stringResource(R.string.card_list_header_button_text),
        onClick = {},
    ),
) { index ->
    // content
}
```

## Stack with button accessory and section header button

* accessory button is not shown if `headerButton` is set

```Kotlin
import androidx.annotation.StringRes
import net.skyscanner.backpack.compose.cardlist.stack.BpkStackCardList
import net.skyscanner.backpack.compose.cardlist.stack.BpkStackCardAccessoryStyle
import net.skyscanner.backpack.compose.sectionheader.BpkSectionHeaderButton

BpkStackCardList(
    title = stringResource(R.string.card_list_title),
    description = stringResource(R.string.card_list_description),
    totalCount = 5,
    accessoryStyle = BpkStackCardAccessoryStyle.Button(
        title = stringResource(R.string.card_list_add_item),
        icon = BpkIcon.AddCircle,
        onClick = {},
    ),
    headerButton = BpkSectionHeaderButton(
        text = stringResource(R.string.card_list_header_button_text),
        onClick = {},
    ),
) { index ->
    // content
}
```

# Stack Column Variants 
> **NOTICE**: The column variant should only be used when the component is to be placed inside of a scrollable View/Composable or one with infinite height



## Stack - Column Variant 
* To be used inside of a scrollable layout or when used inside of a layout with infinite height (`RecyclerView`/`LazyColumn`/`LazyList`)
* Important note: this component does *NOT* support scrolling
```Kotlin
import androidx.annotation.StringRes
import net.skyscanner.backpack.compose.cardlist.stack.BpkStackCardList

BpkStackCardList(
    title = stringResource(R.string.card_list_title),
    description = stringResource(R.string.card_list_description),
    totalCount = 3,
    insideScrollableView = true
) { index ->
    // content
}
```



## Stack with expand accessory - Column Variant 

```Kotlin
import androidx.annotation.StringRes
import net.skyscanner.backpack.compose.cardlist.stack.BpkStackCardList
import net.skyscanner.backpack.compose.cardlist.stack.BpkStackCardAccessoryStyle

BpkStackCardList(
    title = stringResource(R.string.card_list_title),
    description = stringResource(R.string.card_list_description),
    totalCount = 5,
    insideScrollableView = true,
    accessoryStyle = BpkStackCardAccessoryStyle.Expand(
        expandText = stringResource(R.string.card_list_show_more),
        collapsedText = stringResource(R.string.card_list_show_less),
        collapsedCount = 2,
    ),
) { index ->
    // content
}
```

## Stack with button accessory - Column Variant 

```Kotlin
import androidx.annotation.StringRes
import net.skyscanner.backpack.compose.cardlist.stack.BpkStackCardList
import net.skyscanner.backpack.compose.cardlist.stack.BpkStackCardAccessoryStyle

BpkStackCardList(
    title = stringResource(R.string.card_list_title),
    description = stringResource(R.string.card_list_description),
    totalCount = 5,
    insideScrollableView = true,
    accessoryStyle = BpkStackCardAccessoryStyle.Button(
        title = stringResource(R.string.card_list_add_item),
        icon = BpkIcon.AddCircle,
        onClick = {},
    )
) { index ->
    // content
}
```

## Stack with expand accessory and section header button - Column Variant 

```Kotlin
import androidx.annotation.StringRes
import net.skyscanner.backpack.compose.cardlist.stack.BpkStackCardList
import net.skyscanner.backpack.compose.cardlist.stack.BpkStackCardAccessoryStyle
import net.skyscanner.backpack.compose.sectionheader.BpkSectionHeaderButton

BpkStackCardList(
    title = stringResource(R.string.card_list_title),
    description = stringResource(R.string.card_list_description),
    totalCount = 5,
    insideScrollableView = true,
    accessoryStyle = BpkStackCardAccessoryStyle.Expand(
        expandText = stringResource(R.string.card_list_show_more),
        collapsedText = stringResource(R.string.card_list_show_less),
        collapsedCount = 2,
    ),
    headerButton = BpkSectionHeaderButton(
        text = stringResource(R.string.card_list_header_button_text),
        onClick = {},
    ),
) { index ->
    // content
}
```

## Stack with button accessory and section header button - Column Variant 
* accessory button is not shown if `headerButton` is set

```Kotlin
import androidx.annotation.StringRes
import net.skyscanner.backpack.compose.cardlist.stack.BpkStackCardList
import net.skyscanner.backpack.compose.cardlist.stack.BpkStackCardAccessoryStyle
import net.skyscanner.backpack.compose.sectionheader.BpkSectionHeaderButton

BpkStackCardList(
    title = stringResource(R.string.card_list_title),
    description = stringResource(R.string.card_list_description),
    totalCount = 5,
    insideScrollableView = true,
    accessoryStyle = BpkStackCardAccessoryStyle.Button(
        title = stringResource(R.string.card_list_add_item),
        icon = BpkIcon.AddCircle,
        onClick = {},
    ),
    headerButton = BpkSectionHeaderButton(
        text = stringResource(R.string.card_list_header_button_text),
        onClick = {},
    ),
) { index ->
    // content
}
```

# Stack with controls content, empty content and two columns when wide

These options work with both the lazy and the column (`isInScrollableContainer = true`) variants.

* `controlsContent` (optional): shown full width below the section header, including when there are no cards. Use it for things like filter chips. The caller owns any state inside it.
* `emptyContent` (optional): shown instead of the cards and accessory when `totalCount` is `0`.
* `contentPadding` (defaults to none): padding around the list's content. Its horizontal part is not applied to `controlsContent`, which extends to the list's edges so a scrolling chip rail isn't cut off. Supply the inset inside the controls yourself, e.g. `BpkSingleSelectChipGroup(contentPadding = PaddingValues(horizontal = BpkSpacing.Base))`, or `Modifier.padding(horizontal = BpkSpacing.Base)` for content that doesn't scroll.
    * If your controls scroll horizontally, pass the list's horizontal inset as `contentPadding` instead of padding the list with `modifier`. Padding from `modifier` also applies to the controls, so a chip rail would be cut off at that inset.
* `useTwoColumnsWhenWide` (defaults to `false`): shows the cards in two equal-width columns when wide, and in one column otherwise. On Android, "wide" means the current window is wider than 769 dp (the Backpack tablet breakpoint). This is measured on the whole window, not on the space available to the list. It updates when the window is resized or rotated.
    * The section header, `controlsContent`, `emptyContent` and accessory always span the full width.
    * An odd last card keeps its column width, and columns follow the layout direction.
    * `totalCount`, `collapsedCount`, `expandedCount` and the `content` index always count cards, not rows.
    * Each card's state is kept when the number of columns changes.
* The expanded or collapsed state is kept when `totalCount` changes or drops to `0`, as long as the same `BpkStackCardList` stays in the composition.
* Pass `accessoryStyle = null` when every card already fits, so no expand button is shown.

```Kotlin
import androidx.compose.foundation.layout.PaddingValues
import net.skyscanner.backpack.compose.button.BpkButton
import net.skyscanner.backpack.compose.cardlist.stack.BpkStackCardAccessoryStyle
import net.skyscanner.backpack.compose.cardlist.stack.BpkStackCardList
import net.skyscanner.backpack.compose.chipgroup.single.BpkSingleSelectChipGroup
import net.skyscanner.backpack.compose.tokens.BpkSpacing

BpkStackCardList(
    title = stringResource(R.string.card_list_title),
    totalCount = selectedCards.size,
    isInScrollableContainer = true,
    useTwoColumnsWhenWide = true,
    contentPadding = PaddingValues(horizontal = BpkSpacing.Base),
    accessoryStyle = if (selectedCards.size > 2) {
        BpkStackCardAccessoryStyle.Expand(
            expandText = stringResource(R.string.card_list_show_more),
            collapsedText = stringResource(R.string.card_list_show_less),
            collapsedCount = 2,
        )
    } else null,
    controlsContent = {
        BpkSingleSelectChipGroup(
            chips = chips,
            selectedIndex = selectedIndex,
            onItemClicked = { selectedIndex = chips.indexOf(it) },
            contentPadding = PaddingValues(horizontal = BpkSpacing.Base),
        )
    },
    emptyContent = {
        BpkButton(
            text = stringResource(R.string.card_list_find_destination),
            onClick = {},
        )
    },
) { index ->
    // content for selectedCards[index]
}
```
