package com.example.adversarialguardian.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

// Oyun her zaman bu koyu, mistik şemayı kullanır — sistem temasına ya da
// Android 12+ "dynamic color"a bırakmıyoruz, çünkü atmosfer sabit olmalı.
private val GuardianColorScheme = darkColorScheme(
    primary = TorchGold,
    onPrimary = GoldText,
    primaryContainer = TorchGoldDark,
    onPrimaryContainer = TorchGoldLight,

    background = StoneBackground,
    onBackground = Parchment,
    surface = StoneSurface,
    onSurface = Parchment,
    surfaceVariant = StoneVariant,
    onSurfaceVariant = Parchment,

    tertiaryContainer = MossGreen,
    onTertiaryContainer = MossGreenLight,
    errorContainer = DeepRed,
    onErrorContainer = DeepRedLight,

    outline = StoneOutline
)

@Composable
fun AdversarialGuardianTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = GuardianColorScheme,
        typography = Typography,
        content = content
    )
}