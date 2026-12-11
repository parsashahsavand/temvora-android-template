package com.tempelat.template.presentation.screens.about

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.tempelat.template.domain.model.BusinessInfo
import com.tempelat.template.presentation.components.ScreensHeader
import com.tempelat.template.presentation.components.about_C.AboutContactCard
import com.tempelat.template.presentation.components.about_C.AboutHero
import com.tempelat.template.presentation.components.about_C.AboutInfoCard
import com.tempelat.template.presentation.components.about_C.AboutSocialCard
import com.tempelat.template.presentation.components.about_C.AboutTrustCard

@Composable
fun About(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(vertical = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        ScreensHeader(
            title = "درباره ما",
            onBackClick = {
                navController.popBackStack()
            }
        )
        AboutHero()

        Spacer(modifier = Modifier.height(20.dp))

        AboutInfoCard()

        Spacer(modifier = Modifier.height(16.dp))

        AboutTrustCard()

        Spacer(modifier = Modifier.height(16.dp))

        AboutContactCard()

        Spacer(modifier = Modifier.height(16.dp))

        AboutSocialCard()

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "نسخه ${BusinessInfo.appVersion} (${BusinessInfo.buildNumber})",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(12.dp))
    }
}
