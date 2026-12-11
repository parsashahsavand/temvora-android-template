package com.tempelat.template.presentation.components.dialoges

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.LottieConstants
import com.airbnb.lottie.compose.rememberLottieComposition
import com.tempelat.template.R

@Composable
fun SecureBrowserDialog(
    visible: Boolean,
    title: String = "ورود به محیط امن",
    message: String =
        "برای حفظ امنیت حساب کاربری و تراکنش‌های مالی، ادامه این مرحله در محیط امن مرورگر انجام می‌شود.",
    onDismiss: () -> Unit,
    onContinue: () -> Unit
) {

    if (!visible) return

    AlertDialog(
        onDismissRequest = onDismiss,
        icon = {
            LottieAnimation(
                composition = rememberLottieComposition(
                    LottieCompositionSpec.RawRes(R.raw.lock2)
                ).value,
                iterations = LottieConstants.IterateForever,
                modifier = Modifier.size(115.dp)
            )
        },

        title = {
            Text(
                text = title,
                fontWeight = FontWeight.Bold
            )
        },

        text = {

            Column {

                Text(message)

                Spacer(Modifier.height(20.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        Icons.Rounded.Lock,
                        null,
                        tint = Color(0xFF4CAF50),
                        modifier = Modifier.size(18.dp)
                    )

                    Spacer(Modifier.width(8.dp))

                    Text("امنیت بیشتر")
                }

                Spacer(Modifier.height(8.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        Icons.Rounded.Lock,
                        null,
                        tint = Color(0xFF4CAF50),
                        modifier = Modifier.size(18.dp)
                    )

                    Spacer(Modifier.width(8.dp))

                    Text("حفاظت از اطلاعات حساب")
                }

                Spacer(Modifier.height(8.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        Icons.Rounded.Lock,
                        null,
                        tint = Color(0xFF4CAF50),
                        modifier = Modifier.size(18.dp)
                    )

                    Spacer(Modifier.width(8.dp))

                    Text("سازگاری کامل با پرداخت")
                }

                Spacer(Modifier.height(16.dp))

                Text(
                    text = "پس از پایان عملیات می‌توانید در هر زمان به برنامه بازگردید.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        },

        confirmButton = {

            Button(
                onClick = onContinue
            ) {
                Text("ادامه")
            }
        },

        dismissButton = {

            TextButton(
                onClick = onDismiss
            ) {
                Text("انصراف")
            }
        }
    )
}