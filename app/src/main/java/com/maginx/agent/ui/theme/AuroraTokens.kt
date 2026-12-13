package com.maginx.agent.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * AURORA TITANIUM layout tokens.
 *
 * A consistent spacing scale (4 / 8 / 12 / 16 / 20 / 24 / 32 / 40 / 48) and a restrained corner
 * radius scale used across the home and conversation surfaces. Interaction targets always meet the
 * 48 dp accessible minimum ([Touch.min]).
 */
object Aurora {
    object Space {
        val xxs: Dp = 4.dp
        val xs: Dp = 8.dp
        val sm: Dp = 12.dp
        val md: Dp = 16.dp
        val lg: Dp = 20.dp
        val xl: Dp = 24.dp
        val xxl: Dp = 32.dp
        val xxxl: Dp = 40.dp
        val huge: Dp = 48.dp
    }

    object Radius {
        val sm: Dp = 10.dp
        val md: Dp = 16.dp
        val lg: Dp = 22.dp
        val xl: Dp = 28.dp
        val pill: Dp = 999.dp

        val card = RoundedCornerShape(md)
        val button = RoundedCornerShape(lg)
        val field = RoundedCornerShape(md)
    }

    object Touch {
        val min: Dp = 48.dp
    }

    /** Subtle hairline used for editorial dividers. */
    val hairline: Dp = 1.dp
}
