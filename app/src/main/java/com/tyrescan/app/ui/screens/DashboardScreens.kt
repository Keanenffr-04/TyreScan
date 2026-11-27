package com.tyrescan.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.tyrescan.app.navigation.AppMode
import com.tyrescan.app.ui.theme.AccentOrange

@Composable
fun ConsumerDashboardScreen(onChangeMode: () -> Unit) {
    PlaceholderDashboard(
        title = AppMode.Consumer.displayName,
        description = "For individual vehicle owners.",
        onChangeMode = onChangeMode,
    )
}

@Composable
fun ProfessionalDashboardScreen(onChangeMode: () -> Unit) {
    PlaceholderDashboard(
        title = AppMode.Professional.displayName,
        description = "For workshops and inspection businesses.",
        onChangeMode = onChangeMode,
    )
}

@Composable
private fun PlaceholderDashboard(
    title: String,
    description: String,
    onChangeMode: () -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .systemBarsPadding()
            .padding(24.dp),
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.headlineLarge,
            color = MaterialTheme.colorScheme.onBackground,
        )
        Spacer(Modifier.height(8.dp))
        Text(
            text = description,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Spacer(Modifier.height(24.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Text(
                    text = "Placeholder dashboard",
                    style = MaterialTheme.typography.titleLarge,
                    color = AccentOrange,
                )
                Spacer(Modifier.height(8.dp))
                Text(
                    text = "No inspection features are available in version 0.1.0. " +
                        "This screen only confirms that mode selection and navigation work.",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurface,
                )
            }
        }

        Spacer(Modifier.weight(1f))

        OutlinedButton(
            onClick = onChangeMode,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
        ) {
            Text(text = "Change mode")
        }
    }
}
