package com.mrprince.arise.ui.home.components

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.PathBuilder
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

/**
 * Minimal 1.5dp geometric line icons for the ARISE interface.
 */
object AriseIcons {

    val Profile: ImageVector by lazy {
        strokeIcon("Profile") {
            // Head circle
            moveTo(12f, 4.5f)
            arcToRelative(3.25f, 3.25f, 0f, isMoreThanHalf = true, isPositiveArc = true, 0f, 6.5f)
            arcToRelative(3.25f, 3.25f, 0f, isMoreThanHalf = true, isPositiveArc = true, 0f, -6.5f)
            // Shoulders arc
            moveTo(5.5f, 19.25f)
            curveTo(5.5f, 16.1f, 8.4f, 14f, 12f, 14f)
            curveTo(15.6f, 14f, 18.5f, 16.1f, 18.5f, 19.25f)
        }
    }

    val Strength: ImageVector by lazy {
        strokeIcon("Strength") {
            // Minimal geometric bolt
            moveTo(13.2f, 3.5f)
            lineTo(6.5f, 13f)
            horizontalLineTo(12f)
            lineTo(10.8f, 20.5f)
            lineTo(17.5f, 11f)
            horizontalLineTo(12f)
            close()
        }
    }

    val Agility: ImageVector by lazy {
        strokeIcon("Agility") {
            // Minimal speed / motion lines + chevron
            moveTo(4.5f, 8.5f)
            horizontalLineTo(13.5f)
            moveTo(6.5f, 12f)
            horizontalLineTo(19f)
            moveTo(4.5f, 15.5f)
            horizontalLineTo(12f)
            moveTo(15.5f, 8.5f)
            lineTo(19f, 12f)
            lineTo(15.5f, 15.5f)
        }
    }

    val Vitality: ImageVector by lazy {
        strokeIcon("Vitality") {
            // Minimal pulse waveform inside clean frame
            moveTo(3.5f, 12f)
            horizontalLineTo(7f)
            lineTo(9.5f, 6.5f)
            lineTo(13f, 17.5f)
            lineTo(15.5f, 10f)
            lineTo(17f, 12f)
            horizontalLineTo(20.5f)
        }
    }

    val Endurance: ImageVector by lazy {
        strokeIcon("Endurance") {
            // Minimal stopwatch dial
            moveTo(12f, 6.5f)
            arcToRelative(6.75f, 6.75f, 0f, isMoreThanHalf = true, isPositiveArc = true, -0.01f, 0f)
            moveTo(9.75f, 3.5f)
            horizontalLineTo(14.25f)
            moveTo(12f, 13.25f)
            verticalLineTo(9.5f)
            moveTo(12f, 13.25f)
            lineTo(14.75f, 15f)
        }
    }

    val Check: ImageVector by lazy {
        strokeIcon("Check", strokeWidth = 2f) {
            moveTo(6.5f, 12.25f)
            lineTo(10.25f, 16f)
            lineTo(17.5f, 8.25f)
        }
    }

    val Home: ImageVector by lazy {
        strokeIcon("Home") {
            moveTo(4.5f, 10.5f)
            lineTo(12f, 4.25f)
            lineTo(19.5f, 10.5f)
            verticalLineTo(18.75f)
            arcToRelative(1f, 1f, 0f, isMoreThanHalf = false, isPositiveArc = true, -1f, 1f)
            horizontalLineTo(5.5f)
            arcToRelative(1f, 1f, 0f, isMoreThanHalf = false, isPositiveArc = true, -1f, -1f)
            close()
            moveTo(9.75f, 19.75f)
            verticalLineTo(14.25f)
            horizontalLineTo(14.25f)
            verticalLineTo(19.75f)
        }
    }

    val Status: ImageVector by lazy {
        strokeIcon("Status") {
            moveTo(5.5f, 18.5f)
            verticalLineTo(13f)
            moveTo(10f, 18.5f)
            verticalLineTo(8.5f)
            moveTo(14.5f, 18.5f)
            verticalLineTo(11f)
            moveTo(19f, 18.5f)
            verticalLineTo(5.5f)
        }
    }

    val Quests: ImageVector by lazy {
        strokeIcon("Quests") {
            moveTo(5.5f, 4.75f)
            horizontalLineTo(18.5f)
            arcToRelative(1f, 1f, 0f, isMoreThanHalf = false, isPositiveArc = true, 1f, 1f)
            verticalLineTo(18.25f)
            arcToRelative(1f, 1f, 0f, isMoreThanHalf = false, isPositiveArc = true, -1f, 1f)
            horizontalLineTo(5.5f)
            arcToRelative(1f, 1f, 0f, isMoreThanHalf = false, isPositiveArc = true, -1f, -1f)
            verticalLineTo(5.75f)
            arcToRelative(1f, 1f, 0f, isMoreThanHalf = false, isPositiveArc = true, 1f, -1f)
            close()
            moveTo(8.5f, 12f)
            lineTo(11f, 14.5f)
            lineTo(15.75f, 9.5f)
        }
    }

    val Training: ImageVector by lazy {
        strokeIcon("Training") {
            moveTo(7.5f, 12f)
            horizontalLineTo(16.5f)
            moveTo(5.5f, 8.5f)
            verticalLineTo(15.5f)
            moveTo(18.5f, 8.5f)
            verticalLineTo(15.5f)
            moveTo(3.5f, 10f)
            verticalLineTo(14f)
            moveTo(20.5f, 10f)
            verticalLineTo(14f)
        }
    }

    val Calendar: ImageVector by lazy {
        strokeIcon("Calendar") {
            moveTo(4.75f, 6.25f)
            horizontalLineTo(19.25f)
            arcToRelative(1f, 1f, 0f, isMoreThanHalf = false, isPositiveArc = true, 1f, 1f)
            verticalLineTo(18.75f)
            arcToRelative(1f, 1f, 0f, isMoreThanHalf = false, isPositiveArc = true, -1f, 1f)
            horizontalLineTo(4.75f)
            arcToRelative(1f, 1f, 0f, isMoreThanHalf = false, isPositiveArc = true, -1f, -1f)
            verticalLineTo(7.25f)
            arcToRelative(1f, 1f, 0f, isMoreThanHalf = false, isPositiveArc = true, 1f, -1f)
            close()
            moveTo(8f, 3.75f)
            verticalLineTo(6.25f)
            moveTo(16f, 3.75f)
            verticalLineTo(6.25f)
            moveTo(3.75f, 10f)
            horizontalLineTo(20.25f)
        }
    }

    private fun strokeIcon(
        name: String,
        strokeWidth: Float = 1.65f,
        block: PathBuilder.() -> Unit
    ): ImageVector = ImageVector.Builder(
        name = name,
        defaultWidth = 24.dp,
        defaultHeight = 24.dp,
        viewportWidth = 24f,
        viewportHeight = 24f
    ).apply {
        path(
            fill = null,
            stroke = SolidColor(Color.Black),
            strokeLineWidth = strokeWidth,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            pathBuilder = block
        )
    }.build()
}
