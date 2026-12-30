package io.github.aedev.flow.ui.screens.settings.about

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import io.github.aedev.flow.R
import io.github.aedev.flow.ui.components.settings.SettingsPage

@Composable
fun DonationsScreen(onNavigateBack: () -> Unit) {
    SettingsPage(title = stringResource(R.string.support_donations_title), onBack = onNavigateBack) {
        item("donations.unavailable") { Text(stringResource(R.string.yutup_donation_unavailable)) }
    }
}
