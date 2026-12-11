package com.tempelat.template.presentation.components.support_C

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.rounded.Send
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.rounded.Call
import androidx.compose.material.icons.rounded.Email
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tempelat.template.R
import com.tempelat.template.domain.model.BusinessInfo

@Composable
fun QuickActionsCard(
    onCall: () -> Unit,
    onWhatsapp: () -> Unit,
    onTelegram: () -> Unit,
    onWebsite: () -> Unit
) {

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp),
        shape = RoundedCornerShape(28.dp),
        tonalElevation = 2.dp,
        shadowElevation = 2.dp
    ) {

        Column(
            modifier = Modifier.padding(18.dp)
        ) {

            Text(
                text = "دسترسی سریع",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                QuickActionButton(
                    modifier = Modifier.weight(1f),
                    icon = Icons.Rounded.Call,
                    label = "تماس",
                    onClick = onCall
                )

                QuickActionButton(
                    modifier = Modifier.weight(1f),
                    icon2 = R.drawable.instagram_ic,
                    label = "اینستاگرام",
                    onClick = onWhatsapp
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                QuickActionButton(
                    modifier = Modifier.weight(1f),
                    icon = Icons.AutoMirrored.Rounded.Send,
                    label = "تلگرام",
                    onClick = onTelegram
                )

                QuickActionButton(
                    modifier = Modifier.weight(1f),
                    icon2 = R.drawable.web_ic,
                    label = "سایت",
                    onClick = onWebsite
                )
            }
        }
    }
}


@Composable
private fun QuickActionButton(
    modifier: Modifier = Modifier,
    icon: ImageVector = Icons.Filled.Home,
    icon2: Int = 1,
    label: String,
    onClick: () -> Unit
) {

    Surface(
        modifier = modifier
            .height(88.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(22.dp),
        color = MaterialTheme.colorScheme.surfaceVariant
    ) {

        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            if (icon != Icons.Filled.Home) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary
                )
            } else {
                Icon(
                    painter = painterResource(icon2),
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary
                )
            }


            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = label,
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Medium
            )
        }
    }
}


@Composable
fun BusinessInfoCard() {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp),
        shape = RoundedCornerShape(28.dp),
        tonalElevation = 2.dp,
        shadowElevation = 2.dp
    ) {

        Column(
            modifier = Modifier.padding(18.dp)
        ) {

            Text(
                text = "اطلاعات فروشگاه",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(18.dp))

            InfoRow(
                title = "تلفن فروشگاه",
                value = BusinessInfo.phone
            )

            Divider(modifier = Modifier.padding(vertical = 14.dp))

            InfoRow(
                title = "ایمیل",
                value = BusinessInfo.email
            )

            Divider(modifier = Modifier.padding(vertical = 14.dp))

            InfoRow(
                title = "آدرس",
                value = BusinessInfo.address
            )

            Divider(modifier = Modifier.padding(vertical = 14.dp))

            InfoRow(
                title = "ساعات پاسخگویی",
                value = "${BusinessInfo.workDays} • ${BusinessInfo.workHours}"
            )
        }
    }
}


@Composable
private fun InfoRow(
    title: String,
    value: String
) {

    Column {

        Text(
            text = title,
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = value,
            style = MaterialTheme.typography.bodyLarge,
            lineHeight = 24.sp
        )
    }
}


@Composable
fun SocialsCard(
    onInstagram: () -> Unit,
    onTelegram: () -> Unit
) {

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp),
        shape = RoundedCornerShape(28.dp),
        tonalElevation = 2.dp,
        shadowElevation = 2.dp
    ) {

        Column(
            modifier = Modifier.padding(18.dp)
        ) {

            Text(
                text = "شبکه‌های اجتماعی",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(16.dp))

            if (BusinessInfo.showInstagram) {

                SocialRow(
                    title = "اینستاگرام",
                    value = "@${BusinessInfo.instagram}",
                    onClick = onInstagram
                )
            }

            if (BusinessInfo.showInstagram && BusinessInfo.showTelegram) {
                Divider(modifier = Modifier.padding(vertical = 14.dp))
            }

            if (BusinessInfo.showTelegram) {
                SocialRow(
                    title = "تلگرام",
                    value = "@${BusinessInfo.telegram}",
                    onClick = onTelegram
                )
            }
        }
    }
}


@Composable
private fun SocialRow(
    title: String,
    value: String,
    onClick: () -> Unit
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Column(
            modifier = Modifier.weight(1f)
        ) {

            Text(
                text = title,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Medium
            )

            Spacer(modifier = Modifier.height(2.dp))

            Text(
                text = value,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        Icon(
            imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowLeft,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}


@Composable
fun TechnicalSupportCard(
    onTelegram: () -> Unit,
    onEmail: () -> Unit
) {

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp),
        shape = RoundedCornerShape(28.dp),
        tonalElevation = 2.dp,
        shadowElevation = 2.dp
    ) {

        Column(
            modifier = Modifier.padding(15.dp)
        ) {

            Text(
                text = "پشتیبانی فنی برنامه",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "در صورت وجود مشکل در برنامه، خطاهای فنی یا نیاز به راهنمایی، از راه‌های زیر با تیم پشتیبانی ارتباط بگیرید.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                lineHeight = 22.sp
            )

            Spacer(modifier = Modifier.height(16.dp))
            Image(
                painter = painterResource(R.drawable.baner),
                contentDescription = "بنر پشتیبانی",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .clip(RoundedCornerShape(22.dp)),
                contentScale = ContentScale.FillBounds
            )

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedButton(
                onClick = onTelegram,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                shape = RoundedCornerShape(18.dp)
            ) {

                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.Send,
                    contentDescription = null
                )

                Spacer(modifier = Modifier.width(8.dp))

                Text("ارتباط در تلگرام")
            }

            Spacer(modifier = Modifier.height(10.dp))

            OutlinedButton(
                onClick = onEmail,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                shape = RoundedCornerShape(18.dp)
            ) {

                Icon(
                    imageVector = Icons.Rounded.Email,
                    contentDescription = null
                )

                Spacer(modifier = Modifier.width(8.dp))

                Text("ارسال ایمیل")
            }
        }
    }
}