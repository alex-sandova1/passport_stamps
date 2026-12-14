package com.example.stampfolio.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.stampfolio.ui.theme.AgedGold
import com.example.stampfolio.ui.theme.BurgundyPrimary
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

private val VintageButtonShape = RoundedCornerShape(8.dp)
private val VintageTextFieldShape = RoundedCornerShape(6.dp)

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
            .shadow(4.dp, VintageButtonShape),
        enabled = enabled,
        shape = VintageButtonShape,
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
 * Reusable VintageTextField with parchment background, gold border, serif typography,
 * and built-in error supportingText support.
 */
@Composable
fun VintageTextField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    label: String? = null,
    placeholder: String? = null,
    supportingText: String? = null,
    leadingIcon: ImageVector? = null,
    trailingIcon: @Composable (() -> Unit)? = null,
    readOnly: Boolean = false,
    isError: Boolean = false,
    visualTransformation: VisualTransformation = VisualTransformation.None,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    keyboardActions: KeyboardActions = KeyboardActions.Default,
    singleLine: Boolean = true
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier.fillMaxWidth(),
        readOnly = readOnly,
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
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.2.sp
                    ),
                    color = EspressoText,
                    modifier = Modifier
                        .background(ParchmentCream, RoundedCornerShape(4.dp))
                        .padding(horizontal = 4.dp)
                )
            }
        },
        placeholder = placeholder?.let { text ->
            {
                Text(
                    text = text,
                    style = MaterialTheme.typography.bodyMedium,
                    color = CharcoalMuted.copy(alpha = 0.7f)
                )
            }
        },
        supportingText = supportingText?.let { text ->
            {
                Text(
                    text = text,
                    style = MaterialTheme.typography.bodySmall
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
        shape = VintageTextFieldShape,
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = AgedGold,
            unfocusedBorderColor = GoldLeaf.copy(alpha = 0.7f),
            focusedContainerColor = ParchmentLight,
            unfocusedContainerColor = ParchmentCream,
            focusedLabelColor = AgedGold,
            unfocusedLabelColor = EspressoText,
            errorBorderColor = MaterialTheme.colorScheme.error,
            errorSupportingTextColor = MaterialTheme.colorScheme.error,
            cursorColor = EspressoText
        )
    )
}

/**
 * Reusable PassportCoverContainer backed by PassportSurface (Cover state).
 */
@Composable
fun PassportCoverContainer(
    modifier: Modifier = Modifier,
    title: String = "KEEPSAKE PASSPORT",
    subtitle: String = "TRAVELER'S REPUBLIK",
    content: @Composable ColumnScope.() -> Unit
) {
    PassportSurface(
        modifier = modifier,
        state = PassportSurfaceState.Cover,
        title = title,
        subtitle = subtitle,
        content = content
    )
}

/**
 * Reusable VintageCard backed by PassportSurface (PaperPage state).
 */
@Composable
fun VintageCard(
    modifier: Modifier = Modifier,
    title: String? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    PassportSurface(
        modifier = modifier,
        state = PassportSurfaceState.PaperPage,
        title = title,
        content = content
    )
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
        Box(modifier = Modifier.size(360.dp, 640.dp).padding(16.dp)) {
            PassportCoverContainer {
                Text(
                    text = "Welcome to Keepsake Passport. Please present your credentials.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = ParchmentCream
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
