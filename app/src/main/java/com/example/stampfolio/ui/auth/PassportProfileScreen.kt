package com.example.stampfolio.ui.auth

import android.text.format.DateUtils
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ExitToApp
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfoV2
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.window.core.layout.WindowSizeClass
import com.example.stampfolio.domain.model.User
import com.example.stampfolio.ui.components.PassportSurface
import com.example.stampfolio.ui.components.PassportSurfaceState
import com.example.stampfolio.ui.components.VintageButton
import com.example.stampfolio.ui.components.VintageButtonStyle
import com.example.stampfolio.ui.theme.EspressoText
import com.example.stampfolio.ui.theme.GoldLeaf
import com.example.stampfolio.ui.theme.LeatherBrown
import com.example.stampfolio.ui.theme.ParchmentCream
import java.util.Locale

@Composable
fun PassportProfileScreen(
    userId: Long,
    viewModel: AuthViewModel,
    onSignOut: () -> Unit,
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(userId) {
        val current = uiState as? AuthUiState.Profile
        if (current == null || current.user.id != userId) {
            viewModel.loadUserById(userId)
        }
    }

    val user = (uiState as? AuthUiState.Profile)?.user
    val windowSizeClass = currentWindowAdaptiveInfoV2().windowSizeClass
    val isWide = windowSizeClass.isWidthAtLeastBreakpoint(WindowSizeClass.WIDTH_DP_EXPANDED_LOWER_BOUND)
    val scrollState = rememberScrollState()

    Surface(
        modifier = modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        if (user != null) {
            val context = LocalContext.current
            val formattedIssuedDate = remember(user.createdAt, context) {
                DateUtils.formatDateTime(
                    context,
                    user.createdAt,
                    DateUtils.FORMAT_ABBREV_MONTH or DateUtils.FORMAT_SHOW_DATE or DateUtils.FORMAT_SHOW_YEAR
                )
            }
            val passportNumber = remember(user.id) {
                String.format(Locale.US, "KP-%06d", user.id)
            }

            if (isWide) {
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .windowInsetsPadding(WindowInsets.safeDrawing)
                        .verticalScroll(scrollState)
                        .padding(24.dp),
                    horizontalArrangement = Arrangement.spacedBy(24.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    PassportCoverSummary(
                        passportNumber = passportNumber,
                        issuedDate = formattedIssuedDate,
                        modifier = Modifier.weight(1f)
                    )

                    Column(
                        modifier = Modifier.weight(1f),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        HolderIdentityCard(user = user)

                        Spacer(modifier = Modifier.height(24.dp))

                        VintageButton(
                            onClick = onSignOut,
                            text = "Close Passport & Sign Out",
                            icon = Icons.AutoMirrored.Rounded.ExitToApp,
                            modifier = Modifier.fillMaxWidth(),
                            style = VintageButtonStyle.GOLD_EMBOSSED
                        )
                    }
                }
            } else {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .windowInsetsPadding(WindowInsets.safeDrawing)
                        .verticalScroll(scrollState)
                        .padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    PassportCoverSummary(
                        passportNumber = passportNumber,
                        issuedDate = formattedIssuedDate,
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    HolderIdentityCard(user = user)

                    Spacer(modifier = Modifier.height(24.dp))

                    VintageButton(
                        onClick = onSignOut,
                        text = "Close Passport & Sign Out",
                        icon = Icons.AutoMirrored.Rounded.ExitToApp,
                        modifier = Modifier.fillMaxWidth(),
                        style = VintageButtonStyle.GOLD_EMBOSSED
                    )

                    Spacer(modifier = Modifier.height(24.dp))
                }
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .windowInsetsPadding(WindowInsets.safeDrawing)
                    .verticalScroll(scrollState)
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "Loading passport credentials...",
                    style = MaterialTheme.typography.bodyLarge,
                    color = EspressoText
                )
            }
        }
    }
}

@Composable
private fun PassportCoverSummary(
    passportNumber: String,
    issuedDate: String,
    modifier: Modifier = Modifier
) {
    PassportSurface(
        modifier = modifier,
        state = PassportSurfaceState.Cover,
        title = "KEEPSAKE PASSPORT",
        subtitle = "REPUBLIC OF EXPLORERS"
    ) {
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(8.dp),
            color = ParchmentCream,
            border = BorderStroke(1.5.dp, GoldLeaf)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text(
                        text = "PASSPORT NO.",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = LeatherBrown
                    )
                    Text(
                        text = passportNumber,
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        color = EspressoText
                    )
                }
                Column(horizontalAlignment = Alignment.End) {
                    Text(
                        text = "ISSUED ON",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = LeatherBrown
                    )
                    Text(
                        text = issuedDate,
                        style = MaterialTheme.typography.bodyMedium,
                        color = EspressoText
                    )
                }
            }
        }
    }
}

@Composable
private fun HolderIdentityCard(
    user: User,
    modifier: Modifier = Modifier
) {
    PassportSurface(
        modifier = modifier.fillMaxWidth(),
        state = PassportSurfaceState.PaperPage,
        title = "Holder Identity Details"
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            PassportFieldRow(label = "Full Name", value = user.fullName)
            Spacer(modifier = Modifier.height(10.dp))
            PassportFieldRow(label = "Username", value = "@${user.username}")
            Spacer(modifier = Modifier.height(10.dp))
            PassportFieldRow(label = "Email Address", value = user.email)
            Spacer(modifier = Modifier.height(10.dp))
            PassportFieldRow(label = "Country of Origin", value = user.countryOfOrigin)
        }
    }
}

@Composable
fun PassportFieldRow(label: String, value: String) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = label.uppercase(),
            style = MaterialTheme.typography.labelSmall.copy(
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.sp
            ),
            color = LeatherBrown
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyLarge.copy(
                fontWeight = FontWeight.Medium
            ),
            color = EspressoText
        )
    }
}
