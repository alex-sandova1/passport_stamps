package com.example.stampfolio.ui.auth

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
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
import androidx.compose.material.icons.rounded.ExitToApp
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.stampfolio.ui.components.PassportSurface
import com.example.stampfolio.ui.components.PassportSurfaceState
import com.example.stampfolio.ui.components.VintageButton
import com.example.stampfolio.ui.components.VintageButtonStyle
import com.example.stampfolio.ui.theme.EspressoText
import com.example.stampfolio.ui.theme.GoldLeaf
import com.example.stampfolio.ui.theme.LeatherBrown
import com.example.stampfolio.ui.theme.ParchmentCream
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun PassportProfileScreen(
    userId: Long,
    viewModel: AuthViewModel,
    onSignOut: () -> Unit,
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(userId) {
        if (uiState !is AuthUiState.Profile || (uiState as AuthUiState.Profile).user.id != userId) {
            viewModel.loadUserById(userId)
        }
    }

    val profileState = uiState as? AuthUiState.Profile
    val user = profileState?.user

    Surface(
        modifier = modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        BoxWithConstraints(
            modifier = Modifier.fillMaxSize()
        ) {
            val isWide = maxWidth >= 700.dp
            val scrollState = rememberScrollState()

            if (user != null) {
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
                        Column(
                            modifier = Modifier.weight(1f),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            PassportSurface(
                                modifier = Modifier.fillMaxWidth(),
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
                                    Column(modifier = Modifier.padding(16.dp)) {
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.SpaceBetween
                                        ) {
                                            Column {
                                                Text(
                                                    text = "PASSPORT NO.",
                                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                                    color = LeatherBrown
                                                )
                                                Text(
                                                    text = "KP-${String.format("%06d", user.id)}",
                                                    style = MaterialTheme.typography.titleMedium.copy(fontFamily = FontFamily.Serif, fontWeight = FontWeight.Bold),
                                                    color = EspressoText
                                                )
                                            }
                                            Column(horizontalAlignment = Alignment.End) {
                                                Text(
                                                    text = "ISSUED ON",
                                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                                    color = LeatherBrown
                                                )
                                                val dateFormat = SimpleDateFormat("dd MMM yyyy", Locale.getDefault())
                                                Text(
                                                    text = dateFormat.format(Date(user.createdAt)),
                                                    style = MaterialTheme.typography.bodyMedium.copy(fontFamily = FontFamily.Serif),
                                                    color = EspressoText
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        Column(
                            modifier = Modifier.weight(1f),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            PassportSurface(
                                modifier = Modifier.fillMaxWidth(),
                                state = PassportSurfaceState.PaperPage,
                                title = "Holder Identity Details"
                            ) {
                                Column(modifier = Modifier.fillMaxWidth()) {
                                    PassportFieldRow(label = "Full Name", value = user.fullName)
                                    Spacer(modifier = Modifier.height(12.dp))
                                    PassportFieldRow(label = "Username", value = "@${user.username}")
                                    Spacer(modifier = Modifier.height(12.dp))
                                    PassportFieldRow(label = "Email Address", value = user.email)
                                    Spacer(modifier = Modifier.height(12.dp))
                                    PassportFieldRow(label = "Country of Origin", value = user.countryOfOrigin)

                                    Spacer(modifier = Modifier.height(24.dp))

                                    VintageButton(
                                        onClick = onSignOut,
                                        text = "Close Passport & Sign Out",
                                        icon = Icons.Rounded.ExitToApp,
                                        modifier = Modifier.fillMaxWidth(),
                                        style = VintageButtonStyle.GOLD_EMBOSSED
                                    )
                                }
                            }
                        }
                    }
                } else {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .windowInsetsPadding(WindowInsets.safeDrawing)
                            .verticalScroll(scrollState)
                            .padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Spacer(modifier = Modifier.height(8.dp))

                        PassportSurface(
                            modifier = Modifier.fillMaxWidth(),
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
                                Column(
                                    modifier = Modifier.padding(16.dp)
                                ) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Column {
                                            Text(
                                                text = "PASSPORT NO.",
                                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                                color = LeatherBrown
                                            )
                                            Text(
                                                text = "KP-${String.format("%06d", user.id)}",
                                                style = MaterialTheme.typography.titleMedium.copy(fontFamily = FontFamily.Serif, fontWeight = FontWeight.Bold),
                                                color = EspressoText
                                            )
                                        }
                                        Column(horizontalAlignment = Alignment.End) {
                                            Text(
                                                text = "ISSUED ON",
                                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                                color = LeatherBrown
                                            )
                                            val dateFormat = SimpleDateFormat("dd MMM yyyy", Locale.getDefault())
                                            Text(
                                                text = dateFormat.format(Date(user.createdAt)),
                                                style = MaterialTheme.typography.bodyMedium.copy(fontFamily = FontFamily.Serif),
                                                color = EspressoText
                                            )
                                        }
                                    }
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(20.dp))

                        PassportSurface(
                            modifier = Modifier.fillMaxWidth(),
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

                        Spacer(modifier = Modifier.height(24.dp))

                        VintageButton(
                            onClick = onSignOut,
                            text = "Close Passport & Sign Out",
                            icon = Icons.Rounded.ExitToApp,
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
                        style = MaterialTheme.typography.bodyLarge.copy(fontFamily = FontFamily.Serif),
                        color = EspressoText
                    )
                }
            }
        }
    }
}

@Composable
fun PassportFieldRow(label: String, value: String) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = label.uppercase(),
            style = MaterialTheme.typography.labelSmall.copy(
                fontFamily = FontFamily.Serif,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.sp
            ),
            color = LeatherBrown
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyLarge.copy(
                fontFamily = FontFamily.Serif,
                fontWeight = FontWeight.Medium
            ),
            color = EspressoText
        )
    }
}
