package com.nobodyperfecz.pidarkiconpack.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

// `card_corner_radius` was 24dp and `card_elevation` 0dp in the old dimens.xml overrides —
// flat, generously rounded surfaces. Carried over here.
val AppShapes =
    Shapes(
        extraSmall = RoundedCornerShape(8.dp),
        small = RoundedCornerShape(12.dp),
        medium = RoundedCornerShape(20.dp),
        large = RoundedCornerShape(24.dp),
        extraLarge = RoundedCornerShape(28.dp),
    )
