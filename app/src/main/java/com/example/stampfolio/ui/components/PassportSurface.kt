package com.example.stampfolio.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.stampfolio.ui.theme.AgedGold
import com.example.stampfolio.ui.theme.BurgundyPrimary
import com.example.stampfolio.ui.theme.EspressoText
import com.example.stampfolio.ui.theme.LeatherBrown
import com.example.stampfolio.ui.theme.LeatherDark
import com.example.stampfolio.ui.theme.ParchmentCream
import com.example.stampfolio.ui.theme.StampfolioTheme

/**
 * State representing whether the PassportSurface displays as the Passport Cover or an inner Paper Page.
 */
enum class PassportSurfaceState {
    Cover,
    PaperPage
}

/**
 * A reusable Jetpack Compose wrapper composable that renders a vintage passport surface
 * supporting two states (Cover and PaperPage) with pure Compose Canvas, radial vignettes,
 * dashed stitched borders, and spine shadows, dynamically proportioned across all screen sizes.
 */
@Composable
fun PassportSurface(
    modifier: Modifier = Modifier,
    state: PassportSurfaceState = PassportSurfaceState.Cover,
    title: String? = null,
    subtitle: String? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    BoxWithConstraints(
        modifier = modifier
    ) {
        val width = maxWidth
        val height = maxHeight
        val density = androidx.compose.ui.platform.LocalDensity.current

        val cornerRadius = with(density) { (width * 0.02f).toPx() }
        val shape = RoundedCornerShape(width * 0.02f)

        Box(
            modifier = Modifier
                .fillMaxSize()
                .shadow(8.dp, shape)
                .clip(shape)
        ) {
            // Pure Compose Canvas for background, vignettes, spine shadow, and stitched border
            Canvas(modifier = Modifier.matchParentSize()) {
                val w = size.width
                val h = size.height

                when (state) {
                    PassportSurfaceState.Cover -> {
                        val center = Offset(w / 2f, h / 2f)
                        val radius = maxOf(w, h) * 0.8f
                        val coverBrush = Brush.radialGradient(
                            colors = listOf(
                                Color(0xFF351F14), // Rich warm leather center
                                LeatherBrown,
                                LeatherDark
                            ),
                            center = center,
                            radius = radius
                        )
                        drawRect(brush = coverBrush)

                        // Proportional stitched border inset (3.5% of width)
                        val inset = w * 0.035f
                        val strokeWidth = w * 0.0035f
                        val dashEffect = PathEffect.dashPathEffect(floatArrayOf(w * 0.025f, w * 0.02f), 0f)

                        drawRoundRect(
                            color = AgedGold,
                            topLeft = Offset(inset, inset),
                            size = Size(w - (inset * 2), h - (inset * 2)),
                            cornerRadius = CornerRadius(cornerRadius, cornerRadius),
                            style = Stroke(width = strokeWidth, pathEffect = dashEffect)
                        )
                    }
                    PassportSurfaceState.PaperPage -> {
                        val parchmentColor = Color(0xFFF4EDE0)
                        drawRect(color = parchmentColor)

                        val cornerVignette = Brush.radialGradient(
                            colors = listOf(Color.Transparent, Color(0xFF3D2314).copy(alpha = 0.22f)),
                            center = Offset(w / 2f, h / 2f),
                            radius = maxOf(w, h) * 0.75f
                        )
                        drawRect(brush = cornerVignette)

                        val spineWidth = w * 0.12f
                        val spineBrush = Brush.horizontalGradient(
                            colors = listOf(
                                Color(0xFF2C1D11).copy(alpha = 0.3f),
                                Color(0xFF2C1D11).copy(alpha = 0.1f),
                                Color.Transparent
                            ),
                            startX = 0f,
                            endX = spineWidth
                        )
                        drawRect(
                            brush = spineBrush,
                            topLeft = Offset(0f, 0f),
                            size = Size(spineWidth, h)
                        )
                    }
                }
            }

            // Proportional padding based on dimensions
            val horizontalPadding = width * 0.06f
            val verticalPadding = if (state == PassportSurfaceState.Cover) height * 0.035f else height * 0.09f

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = horizontalPadding, vertical = verticalPadding),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                if (state == PassportSurfaceState.Cover) {
                    val emblemSize = minOf(width, height) * 0.12f
                    Box(
                        modifier = Modifier
                            .size(emblemSize)
                            .clip(RoundedCornerShape(emblemSize / 2f))
                            .background(BurgundyPrimary)
                            .border(1.5.dp, AgedGold, RoundedCornerShape(emblemSize / 2f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Verified,
                            contentDescription = "Passport Emblem",
                            tint = AgedGold,
                            modifier = Modifier.size(emblemSize * 0.55f)
                        )
                    }

                    Spacer(modifier = Modifier.height(height * 0.015f))

                    if (title != null) {
                        Text(
                            text = title.uppercase(),
                            style = MaterialTheme.typography.headlineMedium.copy(
                                fontFamily = FontFamily.Serif,
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 2.5.sp
                            ),
                            color = AgedGold,
                            textAlign = TextAlign.Center
                        )
                    }

                    if (subtitle != null) {
                        Spacer(modifier = Modifier.height(height * 0.005f))
                        Text(
                            text = subtitle.uppercase(),
                            style = MaterialTheme.typography.labelMedium.copy(
                                fontFamily = FontFamily.Serif,
                                letterSpacing = 1.5.sp
                            ),
                            color = ParchmentCream.copy(alpha = 0.85f),
                            textAlign = TextAlign.Center
                        )
                    }

                    if (title != null || subtitle != null) {
                        Spacer(modifier = Modifier.height(height * 0.02f))
                    }
                } else {
                    if (title != null) {
                        Text(
                            text = title.uppercase(),
                            style = MaterialTheme.typography.titleLarge.copy(
                                fontFamily = FontFamily.Serif,
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 1.2.sp
                            ),
                            color = EspressoText,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(bottom = height * 0.015f)
                        )
                    }
                }

                content()
            }
        }
    }
}

// ==================== PREVIEWS ====================

@Preview(name = "Passport Surface - Cover State", showBackground = true)
@Composable
fun PassportSurfaceCoverPreview() {
    StampfolioTheme {
        Box(modifier = Modifier.size(360.dp, 640.dp).padding(16.dp)) {
            PassportSurface(
                modifier = Modifier.fillMaxSize(),
                state = PassportSurfaceState.Cover,
                title = "KEEPSAKE PASSPORT",
                subtitle = "REPUBLIC OF TRAVELERS"
            ) {
                Text(
                    text = "Please present your passport to immigration or stamp collection.",
                    style = MaterialTheme.typography.bodyMedium.copy(
                        fontFamily = FontFamily.Serif
                    ),
                    color = ParchmentCream,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(16.dp))
                VintageButton(
                    onClick = {},
                    text = "Open Passport",
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}

@Preview(name = "Passport Surface - Paper Page State", showBackground = true)
@Composable
fun PassportSurfacePaperPagePreview() {
    StampfolioTheme {
        Box(modifier = Modifier.size(360.dp, 640.dp).padding(16.dp)) {
            PassportSurface(
                modifier = Modifier.fillMaxSize(),
                state = PassportSurfaceState.PaperPage,
                title = "Traveler Visas & Stamps"
            ) {
                Text(
                    text = "Page 12 - Visas issued by the Ministry of Exploration.",
                    style = MaterialTheme.typography.bodyMedium.copy(
                        fontFamily = FontFamily.Serif
                    ),
                    color = EspressoText
                )
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = "• Tokyo, Japan - April 2024\n• Paris, France - September 2025",
                    style = MaterialTheme.typography.bodySmall.copy(
                        fontFamily = FontFamily.Serif
                    ),
                    color = EspressoText
                )
            }
        }
    }
}
