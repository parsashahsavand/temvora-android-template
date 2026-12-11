package com.tempelat.template.presentation.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage

@Immutable
data class HomeHeaderConfig(
    val businessName: String,
    val subtitle: String? = null,
    val logo: Any?,
    val showSubtitle: Boolean = true,
)

@Composable
fun HomeHeader(
    config: HomeHeaderConfig,
    canGoBack: Boolean,
    collapsed: Boolean,
    onBackClick: () -> Unit,
    onRefreshClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val logoSize by animateDpAsState(
        targetValue = if (collapsed) 36.dp else 48.dp,
        animationSpec = tween(250),
        label = ""
    )

    val horizontalPadding by animateDpAsState(
        targetValue = if (collapsed) 16.dp else 20.dp,
        animationSpec = tween(250),
        label = ""
    )

    val cornerRadius by animateDpAsState(
        targetValue = if (collapsed) 12.dp else 14.dp,
        animationSpec = tween(250),
        label = ""
    )

    Surface(
        modifier = modifier.fillMaxWidth(),
        color = MaterialTheme.colorScheme.background
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    horizontal = horizontalPadding,
                    vertical = 12.dp
                ),
            verticalAlignment = Alignment.CenterVertically
        ) {

            AnimatedVisibility(
                visible = canGoBack,
                enter = fadeIn() + scaleIn(),
                exit = fadeOut() + scaleOut()
            ) {
                IconButton(
                    onClick = onBackClick,
                    modifier = Modifier.size(40.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.ArrowBack,
                        contentDescription = null
                    )
                }
            }

            if (canGoBack) {
                Spacer(Modifier.width(8.dp))
            }

            AsyncImage(
                model = config.logo,
                contentDescription = config.businessName,
                modifier = Modifier
                    .size(logoSize)
                    .clip(
                        RoundedCornerShape(cornerRadius)
                    )
            )

            Spacer(Modifier.width(10.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {

                Text(
                    text = config.businessName,
                    style = if (collapsed)
                        MaterialTheme.typography.titleSmall
                    else
                        MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1
                )

                AnimatedVisibility(
                    visible = !collapsed && config.subtitle != null,
                    enter = fadeIn() + expandVertically(),
                    exit = fadeOut() + shrinkVertically()
                ) {

                    Text(
                        text = config.subtitle.orEmpty(),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1
                    )
                }
            }

            FilledIconButton(
                onClick = onRefreshClick,
                modifier = Modifier.size(40.dp)
            ) {

                Icon(
                    imageVector = Icons.Rounded.Refresh,
                    contentDescription = null
                )
            }
        }
    }
}
