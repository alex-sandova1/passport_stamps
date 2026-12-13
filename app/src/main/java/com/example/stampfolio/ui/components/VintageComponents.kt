package com.example.stampfolio.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.stampfolio.ui.theme.AgedGold
import com.example.stampfolio.ui.theme.BurgundyPrimary
import com.example.stampfolio.ui.theme.BurgundyLight
import com.example.stampfolio.ui.theme.CharcoalMuted
import com.example.stampfolio.ui.theme.EspressoText
import com.example.stampfolio.ui.theme.GoldLeaf
import com.example.stampfolio.ui.theme.LeatherBrown
import com.example.stampfolio.ui.theme.ParchmentCream
import com.example.stampfolio.ui.theme.ParchmentLight
import com.example.stampfolio.ui.theme.StampfolioTheme

/**
 * Button styles for vintage passport theme.
 */
enum class VintageButtonStyle {
    BURGUNDY_EMBOSSED,
    GOLD_EMBOSSED,
    OUTLINE_PARCHMENT
}

/**
 * Reusable VintageButton with burgundy or gold embossed styling, gold border, and serif typography.
 */
@Composable
fun VintageButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    style: VintageButtonStyle = VintageButtonStyle.BURGUNDY_EMBOSSED,
    icon: ImageVector? = null,
    text: String
) {
    val containerColor = when (style) {
        VintageButtonStyle.BURGUNDY_EMBOSSED -> BurgundyPrimary
        VintageButtonStyle.GOLD_EMBOSSED -> AgedGold
        VintageButtonStyle.OUTLINE_PARCHMENT -> ParchmentCream
    }

    val contentColor = when (style) {
        VintageButtonStyle.BURGUNDY_EMBOSSED -> ParchmentCream
        VintageButtonStyle.GOLD_EMBOSSED -> EspressoText
        VintageButtonStyle.OUTLINE_PARCHMENT -> EspressoText
    }

    val borderStroke = when (style) {
        VintageButtonStyle.BURGUNDY_EMBOSSED -> BorderStroke(1.5.dp, GoldLeaf)
        VintageButtonStyle.GOLD_EMBOSSED -> BorderStroke(1.5.dp, LeatherBrown)
        VintageButtonStyle.OUTLINE_PARCHMENT -> BorderStroke(1.5.dp, GoldLeaf)
    }

    Button(
        onClick = onClick,
        modifier = modifier
            .heightIn(min = 48.dp)
            .shadow(4.dp, RoundedCornerShape(8.dp)),
        enabled = enabled,
        shape = RoundedCornerShape(8.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = containerColor,
            contentColor = contentColor,
            disabledContainerColor = containerColor.copy(alpha = 0.5f),
            disabledContentColor = contentColor.copy(alpha = 0.5f)
        ),
        border = borderStroke,
        contentPadding = PaddingValues(horizontal = 24.dp, vertical = 14.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (icon != null) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp),
                    tint = contentColor
                )
                Spacer(modifier = Modifier.width(8.dp))
            }
            Text(
                text = text.uppercase(),
                style = MaterialTheme.typography.labelLarge.copy(
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.2.sp
                ),
                color = contentColor,
                maxLines = 1
            )
        }
    }
}

/**
 * Reusable VintageTextField with parchment background, subtle gold/brown borders, and serif labels.
 */
@Composable
fun VintageTextField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    label: String? = null,
    placeholder: String? = null,
    leadingIcon: ImageVector? = null,
    trailingIcon: @Composable (() -> Unit)? = null,
    isError: Boolean = false,
    singleLine: Boolean = true,
    visualTransformation: VisualTransformation = VisualTransformation.None,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    keyboardActions: KeyboardActions = KeyboardActions.Default
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier
            .fillMaxWidth()
            .shadow(1.dp, RoundedCornerShape(6.dp)),
        enabled = true,
        readOnly = false,
        textStyle = LocalTextStyle.current.copy(
            fontFamily = FontFamily.Serif,
            fontSize = 16.sp,
            color = EspressoText
        ),
        label = label?.let { text ->
            {
                Text(
                    text = text.uppercase(),
                    style = MaterialTheme.typography.labelMedium.copy(
                        fontFamily = FontFamily.Serif,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.2.sp
                    ),
                    color = EspressoTokenColor()
                )
            }
        },
        placeholder = placeholder?.let { text ->
            {
                Text(
                    text = text,
                    style = MaterialTheme.typography.bodyMedium.copy(
                        fontFamily = FontFamily.Serif,
                        color = CharcoalMuted.copy(alpha = 0.7f)
                    )
                )
            }
        },
        leadingIcon = leadingIcon?.let { icon ->
            {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = LeatherBrown
                )
            }
        },
        trailingIcon = trailingIcon,
        isError = isError,
        visualTransformation = visualTransformation,
        keyboardOptions = keyboardOptions,
        keyboardActions = keyboardActions,
        singleLine = singleLine,
        shape = RoundedCornerShape(6.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = AgedGold,
            unfocusedBorderColor = GoldLeaf.copy(alpha = 0.7f),
            focusedContainerColor = ParchmentLight,
            unfocusedContainerColor = ParchmentCream,
            focusedLabelColor = AgedGold,
            unfocusedLabelColor = EspressoText,
            errorBorderColor = MaterialTheme.colorScheme.error,
            cursorColor = EspressoText
        )
    )
}

@Composable
private fun EspressoTokenColor() = EspressoText

/**
 * Reusable VintageCard / PassportCoverContainer with leather texture/gradient, subtle gold border,
 * and crest-like decorative header mimicking a physical passport.
 */
@Composable
fun PassportCoverContainer(
    modifier: Modifier = Modifier,
    title: String = "KEEPSAKE PASSPORT",
    subtitle: String = "TRAVELER'S REPUBLIK",
    content: @Composable ColumnScope.() -> Unit
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .shadow(8.dp, RoundedCornerShape(12.dp))
            .border(2.dp, AgedGold, RoundedCornerShape(12.dp)),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = BurgundyPrimary
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            BurgundyPrimary,
                            BurgundyPrimary.copy(alpha = 0.85f),
                            LeatherBrown.copy(alpha = 0.9f)
                        )
                    )
                )
                .padding(24.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Crest / Emblem decoration
                Box(
                    modifier = Modifier
                        .size(64.dp)
                        .border(1.5.dp, AgedGold, RoundedCornerShape(32.dp))
                        .background(BurgundyPrimary, RoundedCornerShape(32.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Verified,
                        contentDescription = "Passport Crest",
                        tint = AgedGold,
                        modifier = Modifier.size(36.dp)
                    )
                }
                
                Spacer(modifier = Modifier.height(16.dp))
                
                Text(
                    text = title.uppercase(),
                    style = MaterialTheme.typography.headlineLarge.copy(
                        fontFamily = FontFamily.Serif,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 2.5.sp
                    ),
                    color = AgedGold
                )
                
                Text(
                    text = subtitle.uppercase(),
                    style = MaterialTheme.typography.labelMedium.copy(
                        fontFamily = FontFamily.Serif,
                        letterSpacing = 1.5.sp
                    ),
                    color = ParchmentCream.copy(alpha = 0.8f)
                )
                
                Spacer(modifier = Modifier.height(20.dp))
                
                // Content section with parchment/card overlay or contrasting panel
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(8.dp),
                    color = ParchmentCream,
                    border = BorderStroke(1.dp, GoldLeaf)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        content = content
                    )
                }
            }
        }
    }
}

/**
 * Reusable VintageCard for inner passport pages or stamps.
 */
@Composable
fun VintageCard(
    modifier: Modifier = Modifier,
    title: String? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .shadow(4.dp, RoundedCornerShape(8.dp))
            .border(1.dp, GoldLeaf, RoundedCornerShape(8.dp)),
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(
            containerColor = ParchmentCream
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            if (title != null) {
                Text(
                    text = title.uppercase(),
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.2.sp
                    ),
                    color = EspressoText,
                    modifier = Modifier.padding(bottom = 12.dp)
                )
            }
            content()
        }
    }
}

// ==================== PREVIEWS ====================

@Preview(name = "Vintage Button Preview", showBackground = true)
@Composable
fun VintageButtonPreview() {
    StampfolioTheme {
        Column(modifier = Modifier.padding(16.dp)) {
            VintageButton(
                onClick = {},
                text = "Stamp Passport",
                icon = Icons.Rounded.Verified,
                style = VintageButtonStyle.BURGUNDY_EMBOSSED
            )
            Spacer(modifier = Modifier.height(8.dp))
            VintageButton(
                onClick = {},
                text = "Gold Seal",
                style = VintageButtonStyle.GOLD_EMBOSSED
            )
            Spacer(modifier = Modifier.height(8.dp))
            VintageButton(
                onClick = {},
                text = "View Visas",
                style = VintageButtonStyle.OUTLINE_PARCHMENT
            )
        }
    }
}

@Preview(name = "Vintage Text Field Preview", showBackground = true)
@Composable
fun VintageTextFieldPreview() {
    StampfolioTheme {
        Column(modifier = Modifier.padding(16.dp)) {
            VintageTextField(
                value = "Aurelius Traveler",
                onValueChange = {},
                label = "Traveler Name",
                placeholder = "Enter full name"
            )
        }
    }
}

@Preview(name = "Passport Cover Container Preview", showBackground = true)
@Composable
fun PassportCoverPreview() {
    StampfolioTheme {
        Column(modifier = Modifier.padding(16.dp)) {
            PassportCoverContainer {
                Text(
                    text = "Welcome to Keepsake Passport. Please present your credentials.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = EspressoText
                )
                Spacer(modifier = Modifier.height(12.dp))
                VintageButton(
                    onClick = {},
                    text = "Open Passport",
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}
