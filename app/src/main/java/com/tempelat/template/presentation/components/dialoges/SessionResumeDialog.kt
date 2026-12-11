package com.tempelat.template.presentation.components.dialoges

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.LottieConstants
import com.airbnb.lottie.compose.rememberLottieComposition
import com.tempelat.template.R

@Composable
fun SessionResumeDialog(
    visible: Boolean,
    onDismiss: () -> Unit
) {
    if (!visible) return

    AlertDialog(
        onDismissRequest = onDismiss,
        icon = {
            LottieAnimation(
                composition = rememberLottieComposition(
                    LottieCompositionSpec.RawRes(R.raw.security)
                ).value,
                iterations = LottieConstants.IterateForever,
                modifier = Modifier.size(130.dp)
            )
        },
        confirmButton = {
            Button(
                modifier = Modifier.fillMaxWidth(),
                onClick = onDismiss,
                shape = RoundedCornerShape(16.dp)
            ) {
                Text("متوجه شدم")
            }
        },
        title = {
            Text(
                text = "با موفقیت به برنامه بازگشتید",
                style = MaterialTheme.typography.titleLarge,
                textAlign = TextAlign.Center
            )
        },
        text = {
            Column {

                Text(
                    text =
                        "برای حفظ امنیت حساب کاربری، ورود و پرداخت در محیط امن مرورگر انجام می‌شود.",
                    style = MaterialTheme.typography.bodyMedium
                )

                Spacer(Modifier.height(16.dp))

                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFFE8F5E9)
                    ),
                    shape = RoundedCornerShape(16.dp)
                ) {

                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {

                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                Icons.Rounded.CheckCircle,
                                null,
                                tint = Color(0xFF2E7D32)
                            )

                            Spacer(Modifier.width(8.dp))

                            Text(
                                "اطلاعات شما محفوظ است",
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF2E7D32)
                            )
                        }

                        Spacer(Modifier.height(12.dp))

                        Text("• حساب کاربری شما حذف نشده است.")
                        Text("• سفارش‌ها و سبد خرید محفوظ هستند.")
                        Text("• با ورود دوباره به حساب کاربری و حالت امن همه اطلاعات قبلی نمایش داده می‌شود.")
                    }
                }
            }
        },
        shape = RoundedCornerShape(28.dp)
    )
}