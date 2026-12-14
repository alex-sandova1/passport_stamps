package com.example.stampfolio.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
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
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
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

private val PassportSurfaceShape = RoundedCornerShape(10.dp)
private val CoverLeatherHighlight = Color(0xFF351F14)
private val PaperPageBase = Color(0xFFF4EDE0)
private val PaperVignetteEdge = Color(0xFF3D2314).copy(alpha = 0.22f)
private val SpineShadowDark = Color(0xFF2C1D11).copy(alpha = 0.3f)
private val SpineShadowMid = Color(0xFF2C1D11).copy(alpha = 0.1f)

/**
 * A reusable Jetpack Compose wrapper composable that renders a vintage passport surface
 * supporting two states (Cover and PaperPage) with cached draw brushes, radial vignettes,
 * dashed stitched borders, and spine shadows.
 */
@Composable
fun PassportSurface(
    modifier: Modifier = Modifier,
    state: PassportSurfaceState = PassportSurfaceState.Cover,
    title: String? = null,
    subtitle: String? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    Box(
        modifier = modifier
            .shadow(8.dp, PassportSurfaceShape)
            .clip(PassportSurfaceShape)
            .drawWithCache {
                val w = size.width
                val h = size.height
                val cornerRadiusPx = 10.dp.toPx()

                when (state) {
                    PassportSurfaceState.Cover -> {
                        val coverBrush = Brush.radialGradient(
                            colors = listOf(
                                CoverLeatherHighlight,
                                LeatherBrown,
                                LeatherDark
                            ),
                            center = Offset(w / 2f, h / 2f),
                            radius = maxOf(w, h).coerceAtLeast(1f) * 0.8f
                        )
                        val inset = w * 0.035f
                        val stroke = Stroke(
                            width = (w * 0.0035f).coerceAtLeast(1.dp.toPx()),
                            pathEffect = PathEffect.dashPathEffect(
                                floatArrayOf(w * 0.025f, w * 0.02f),
                                0f
                            )
                        )
                        val borderTopLeft = Offset(inset, inset)
                        val borderSize = Size(
                            (w - inset * 2).coerceAtLeast(0f),
                            (h - inset * 2).coerceAtLeast(0f)
                        )
                        val borderCorner = CornerRadius(cornerRadiusPx, cornerRadiusPx)

                        onDrawBehind {
                            drawRect(brush = coverBrush)
                            drawRoundRect(
                                color = AgedGold,
                                topLeft = borderTopLeft,
                                size = borderSize,
                                cornerRadius = borderCorner,
                                style = stroke
                            )
                        }
                    }

                    PassportSurfaceState.PaperPage -> {
                        val cornerVignette = Brush.radialGradient(
                            colors = listOf(Color.Transparent, PaperVignetteEdge),
                            center = Offset(w / 2f, h / 2f),
                            radius = maxOf(w, h).coerceAtLeast(1f) * 0.75f
                        )
                        val spineWidth = w * 0.12f
                        val spineBrush = Brush.horizontalGradient(
                            colors = listOf(
                                SpineShadowDark,
                                SpineShadowMid,
                                Color.Transparent
                            ),
                            startX = 0f,
                            endX = spineWidth.coerceAtLeast(1f)
                        )
                        val spineSize = Size(spineWidth, h)

                        onDrawBehind {
                            drawRect(color = PaperPageBase)
                            drawRect(brush = cornerVignette)
                            drawRect(
                                brush = spineBrush,
                                topLeft = Offset.Zero,
                                size = spineSize
                            )
                        }
                    }
                }
            }
    ) {
        val verticalPadding = if (state == PassportSurfaceState.Cover) 24.dp else 28.dp

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp, vertical = verticalPadding),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            if (state == PassportSurfaceState.Cover) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(BurgundyPrimary)
                        .border(1.5.dp, AgedGold, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Verified,
                        contentDescription = "Passport Emblem",
                        tint = AgedGold,
                        modifier = Modifier.size(26.dp)
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                if (title != null) {
                    Text(
                        text = title.uppercase(),
                        style = MaterialTheme.typography.headlineMedium.copy(
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 2.5.sp
                        ),
                        color = AgedGold,
                        textAlign = TextAlign.Center
                    )
                }

                if (subtitle != null) {
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = subtitle.uppercase(),
                        style = MaterialTheme.typography.labelMedium.copy(
                            letterSpacing = 1.5.sp
                        ),
                        color = ParchmentCream.copy(alpha = 0.85f),
                        textAlign = TextAlign.Center
                    )
                }

                if (title != null || subtitle != null) {
                    Spacer(modifier = Modifier.height(14.dp))
                }
            } else if (title != null) {
                Text(
                    text = title.uppercase(),
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.2.sp
                    ),
                    color = EspressoText,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 12.dp)
                )
            }

            content()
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
                    style = MaterialTheme.typography.bodyMedium,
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
                    style = MaterialTheme.typography.bodyMedium,
                    color = EspressoText
                )
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = "• Tokyo, Japan - April 2024\n• Paris, France - September 2025",
                    style = MaterialTheme.typography.bodySmall,
                    color = EspressoText
                )
            }
        }
    }
}
