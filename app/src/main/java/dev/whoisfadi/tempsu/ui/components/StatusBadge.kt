package dev.whoisfadi.tempsu.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import dev.whoisfadi.tempsu.domain.model.BackendConnectionState
import dev.whoisfadi.tempsu.domain.model.RootSessionState
import dev.whoisfadi.tempsu.ui.theme.AccentCyan
import dev.whoisfadi.tempsu.ui.theme.AccentTeal
import dev.whoisfadi.tempsu.ui.theme.StatusAmber
import dev.whoisfadi.tempsu.ui.theme.StatusCoral
import dev.whoisfadi.tempsu.ui.theme.StatusSlate

@Composable
fun RootSessionStatusBadge(
    state: RootSessionState,
    modifier: Modifier = Modifier
) {
    val (accent, container) = when (state) {
        RootSessionState.BACKEND_NOT_CONNECTED -> StatusCoral to StatusCoral.copy(alpha = 0.12f)
        RootSessionState.NOT_CHECKED -> StatusSlate to StatusSlate.copy(alpha = 0.12f)
        RootSessionState.NOT_HOOKED -> StatusSlate to StatusSlate.copy(alpha = 0.12f)
        RootSessionState.HOOKED_ROOT_NOT_CONFIRMED -> StatusAmber to StatusAmber.copy(alpha = 0.14f)
        RootSessionState.ROOTED_VERIFIED -> AccentTeal to AccentTeal.copy(alpha = 0.14f)
        RootSessionState.SESSION_ENDED -> AccentCyan to AccentCyan.copy(alpha = 0.12f)
    }

    StatusPill(
        label = state.label,
        accentColor = accent,
        containerColor = container,
        modifier = modifier
    )
}

@Composable
fun BackendStatusBadge(
    state: BackendConnectionState,
    modifier: Modifier = Modifier
) {
    val (accent, container) = when (state) {
        BackendConnectionState.DISCONNECTED -> StatusCoral to StatusCoral.copy(alpha = 0.12f)
        BackendConnectionState.CONNECTING -> StatusAmber to StatusAmber.copy(alpha = 0.14f)
        BackendConnectionState.CONNECTED -> AccentTeal to AccentTeal.copy(alpha = 0.14f)
        BackendConnectionState.ERROR -> StatusCoral to StatusCoral.copy(alpha = 0.16f)
    }

    StatusPill(
        label = state.label,
        accentColor = accent,
        containerColor = container,
        modifier = modifier
    )
}

@Composable
fun StatusPill(
    label: String,
    accentColor: Color,
    containerColor: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(50),
        color = containerColor,
        border = BorderStroke(1.dp, accentColor.copy(alpha = 0.38f))
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(8.dp)
                    .clip(CircleShape)
                    .background(accentColor)
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = accentColor,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}
