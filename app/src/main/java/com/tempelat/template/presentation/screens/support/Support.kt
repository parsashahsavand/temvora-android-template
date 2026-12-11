package com.tempelat.template.presentation.screens.support

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.tempelat.template.presentation.components.ScreensHeader
import com.tempelat.template.presentation.components.support_C.BusinessInfoCard
import com.tempelat.template.presentation.components.support_C.QuickActionsCard
import com.tempelat.template.presentation.components.support_C.SocialsCard
import com.tempelat.template.presentation.components.support_C.SupportHero
import com.tempelat.template.presentation.components.support_C.TechnicalSupportCard

@Composable
fun Support(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(vertical = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        ScreensHeader(
            title = "ارتباط با ما",
            onBackClick = {
                navController.popBackStack()
            }
        )

        SupportHero(
            onCallClick = {
                val intent = Intent(
                    Intent.ACTION_DIAL,
                    Uri.parse("tel:09189146687")
                )
                context.startActivity(intent)
            }
        )

        Spacer(Modifier.height(24.dp))

        QuickActionsCard(
            onCall = {
                // TODO: تماس
            },
            onWhatsapp = {
                // TODO: واتساپ
            },
            onTelegram = {
                // TODO: تلگرام
            },
            onWebsite = {
                // TODO: سایت
            }
        )

        Spacer(Modifier.height(16.dp))

        BusinessInfoCard()

        Spacer(Modifier.height(16.dp))

        SocialsCard(
            onInstagram = {
                // TODO: اینستاگرام
            },
            onTelegram = {
                // TODO: تلگرام
            }
        )

        Spacer(Modifier.height(16.dp))

        TechnicalSupportCard(
            onTelegram = {
                val intent = Intent(
                    Intent.ACTION_VIEW,
                    Uri.parse("https://t.me/Ppprsa_sh")
                )
                context.startActivity(intent)
            },
            onEmail = {
                val intent = Intent(
                    Intent.ACTION_SENDTO,
                    Uri.parse("mailto:baparsa6@gmail.com")
                )
                context.startActivity(intent)
            }
        )

        Spacer(Modifier.height(24.dp))
    }
}