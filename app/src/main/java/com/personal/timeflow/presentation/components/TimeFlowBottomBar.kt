package com.personal.timeflow.presentation.components

import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import com.personal.timeflow.presentation.navigation.TimeFlowDestination

@Composable
fun TimeFlowBottomBar(
    currentRoute: String?,
    onSelect: (TimeFlowDestination) -> Unit,
) {
    NavigationBar {
        TimeFlowDestination.entries.forEach { destination ->
            NavigationBarItem(
                selected = currentRoute == destination.route,
                onClick = { onSelect(destination) },
                icon = { Icon(painterResource(destination.icon), contentDescription = null) },
                label = {
                    Text(stringResource(destination.label), maxLines = 1, overflow = TextOverflow.Ellipsis)
                },
                modifier = Modifier.testTag("nav_${destination.route}"),
            )
        }
    }
}
