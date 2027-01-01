package io.github.mndl27.teldrive.core.ui

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutLinearInEasing
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.heightIn
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalWindowInfo
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntRect
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Popup
import androidx.compose.ui.window.PopupPositionProvider
import androidx.compose.ui.window.PopupProperties

/** Gap between the trigger button and the popup edge. */
private val ANCHOR_GAP = 4.dp

/** Minimum distance kept between the popup and the window edges. */
private val EDGE_MARGIN = 8.dp

/**
 * A menu popup anchored to a trigger button.
 *
 * Unlike a bare [Popup] with a fixed alignment, the menu is centred horizontally on [anchorBounds]
 * (clamped inside the window), prefers the space below the trigger and flips above it when the
 * lower half is too short. Opening fades and scales the menu in from the edge nearest the trigger;
 * closing plays the reverse animation before [onDismissed] runs, so callers can defer the selected
 * action until the exit transition finishes.
 *
 * [anchorBounds] must be in window coordinates (for example from `boundsInWindow()`); while it is
 * [IntRect.Zero] the menu is measured without a height cap.
 */
@OptIn(ExperimentalComposeUiApi::class)
@Composable
fun AnchoredMenuPopup(
    expanded: Boolean,
    anchorBounds: IntRect,
    onDismissRequest: () -> Unit,
    onDismissed: () -> Unit,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit,
) {
    val density = LocalDensity.current
    val windowHeightPx = LocalWindowInfo.current.containerSize.height
    val maxHeight: Dp? =
        remember(anchorBounds, windowHeightPx, density) {
            val gap = with(density) { ANCHOR_GAP.roundToPx() }
            val margin = with(density) { EDGE_MARGIN.roundToPx() }
            if (windowHeightPx <= 0 || anchorBounds.height <= 0) {
                null
            } else {
                val below = windowHeightPx - anchorBounds.bottom - gap - margin
                val above = anchorBounds.top - gap - margin
                maxOf(below, above).takeIf { it > 0 }?.let { with(density) { it.toDp() } }
            }
        }

    val placement = remember { MenuPlacement() }
    val progress = remember { Animatable(0f) }
    var present by remember { mutableStateOf(expanded) }

    LaunchedEffect(expanded) {
        if (expanded) {
            present = true
            progress.animateTo(
                targetValue = 1f,
                animationSpec = tween(durationMillis = OPEN_MS, easing = FastOutSlowInEasing),
            )
        } else if (present) {
            progress.animateTo(
                targetValue = 0f,
                animationSpec = tween(durationMillis = CLOSE_MS, easing = FastOutLinearInEasing),
            )
            present = false
            onDismissed()
        }
    }

    if (!present) return

    val provider =
        remember(density) {
            with(density) {
                AnchoredMenuPositionProvider(
                    gapPx = ANCHOR_GAP.roundToPx(),
                    marginPx = EDGE_MARGIN.roundToPx(),
                    placement = placement,
                )
            }
        }
    Popup(
        popupPositionProvider = provider,
        onDismissRequest = onDismissRequest,
        properties = PopupProperties(focusable = true),
    ) {
        Box(
            modifier =
                modifier
                    .then(if (maxHeight != null) Modifier.heightIn(max = maxHeight) else Modifier)
                    .graphicsLayer {
                        val value = progress.value
                        alpha = value
                        val scale = MIN_SCALE + (1f - MIN_SCALE) * value
                        scaleX = scale
                        scaleY = scale
                        transformOrigin = TransformOrigin(0.5f, placement.originY)
                    },
        ) {
            content()
        }
    }
}

/** Placement hints recorded while the popup is laid out. */
private class MenuPlacement {
    /**
     * Vertical pivot of the scale transition: `0f` when the menu opens below the trigger (grows
     * from its top edge) and `1f` when it flips above the trigger (grows from its bottom edge).
     */
    var originY: Float = 0f
}

private class AnchoredMenuPositionProvider(
    private val gapPx: Int,
    private val marginPx: Int,
    private val placement: MenuPlacement,
) : PopupPositionProvider {
    override fun calculatePosition(
        anchorBounds: IntRect,
        windowSize: IntSize,
        layoutDirection: LayoutDirection,
        popupContentSize: IntSize,
    ): IntOffset {
        val windowWidth = windowSize.width.coerceAtLeast(anchorBounds.right)
        val windowHeight = windowSize.height.coerceAtLeast(anchorBounds.bottom)
        val popupWidth = popupContentSize.width
        val popupHeight = popupContentSize.height

        val centeredX = anchorBounds.left + anchorBounds.width / 2 - popupWidth / 2
        val maxX = (windowWidth - popupWidth - marginPx).coerceAtLeast(marginPx)
        val x = centeredX.coerceIn(marginPx, maxX)

        val spaceBelow = windowHeight - anchorBounds.bottom - gapPx - marginPx
        val spaceAbove = anchorBounds.top - gapPx - marginPx
        val placeBelow = popupHeight <= spaceBelow || spaceBelow >= spaceAbove
        val desiredY =
            if (placeBelow) anchorBounds.bottom + gapPx
            else anchorBounds.top - gapPx - popupHeight
        val maxY = (windowHeight - popupHeight - marginPx).coerceAtLeast(marginPx)
        val y = desiredY.coerceIn(marginPx, maxY)

        placement.originY = if (placeBelow) 0f else 1f
        return IntOffset(x, y)
    }
}

private const val OPEN_MS = 200
private const val CLOSE_MS = 140
private const val MIN_SCALE = 0.9f
