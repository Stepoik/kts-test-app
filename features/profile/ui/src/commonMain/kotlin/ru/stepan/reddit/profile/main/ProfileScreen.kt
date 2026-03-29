package ru.stepan.reddit.profile.main

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import org.jetbrains.compose.resources.stringResource
import ru.stepan.reddit.uikit.components.HorizontalSpacer
import ru.stepan.reddit.uikit.dimens
import testapp.features.profile.ui.generated.resources.Res
import testapp.features.profile.ui.generated.resources.knowledge
import testapp.features.profile.ui.generated.resources.logout
import testapp.features.profile.ui.generated.resources.reputation
import testapp.features.profile.ui.generated.resources.subscribers

@Composable
fun ProfileScreen(component: MainProfileComponent) {
    when (val state = component.state.collectAsStateWithLifecycle().value) {
        is ProfileScreenState.Loading -> {}
        is ProfileScreenState.Loaded -> {
            ProfileScreen(component, state)
        }

        else -> {}
    }
}

@Composable
private fun ProfileScreen(component: MainProfileComponent, state: ProfileScreenState.Loaded) {
    Scaffold { innerPadding ->
        Column(
            Modifier
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = MaterialTheme.dimens.paddings.md),
            verticalArrangement = Arrangement.spacedBy(MaterialTheme.dimens.paddings.md)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                AsyncImage(
                    state.avatar, contentDescription = state.fullName,
                    modifier = Modifier.size(MaterialTheme.dimens.sizes.imageLarge)
                )
                HorizontalSpacer(MaterialTheme.dimens.paddings.md)
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(state.followersCount.toString(), fontWeight = FontWeight.SemiBold)
                    Text(
                        stringResource(Res.string.subscribers),
                        color = MaterialTheme.colorScheme.onBackground.copy(0.6f)
                    )
                }
            }
            Text(state.fullName, style = MaterialTheme.typography.titleLarge)
            ProfileInfoRow(stringResource(Res.string.reputation), state.reputation)
            ProfileInfoRow(stringResource(Res.string.knowledge), state.knowledge)
            Button(
                onClick = component::onLogout,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
            ) {
                Text(stringResource(Res.string.logout))
            }
        }
    }
}

@Composable
private fun ProfileInfoRow(title: String, value: Long) {
    Row {
        Text(value.toString(), fontWeight = FontWeight.SemiBold)
        HorizontalSpacer(MaterialTheme.dimens.paddings.sm)
        Text(title, color = MaterialTheme.colorScheme.onBackground.copy(0.6f))
    }
}