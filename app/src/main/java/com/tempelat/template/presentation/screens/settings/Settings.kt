package com.tempelat.template.presentation.screens.settings

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.Notifications
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.Warning
import androidx.compose.material3.Divider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.example.jade.presentation.aa_Navigation.About
import com.tempelat.template.domain.model.BusinessInfo
import com.tempelat.template.presentation.components.ScreensHeader
import com.tempelat.template.presentation.components.setting_C.PrivacyBottomSheet
import com.tempelat.template.presentation.components.setting_C.SettingsItem
import com.tempelat.template.presentation.components.setting_C.SettingsSection
import com.tempelat.template.presentation.components.setting_C.SettingsSwitchItem
import com.tempelat.template.presentation.components.setting_C.ThemeBottomSheet
import com.tempelat.template.presentation.components.setting_C.ThemeMode

@Composable
fun Settings(
    navController: NavController,
    modifier: Modifier = Modifier,
    viewModel: Setting_ViewModel = hiltViewModel()
) {
    val context = LocalContext.current
    val themeMode by viewModel.themeMode.collectAsStateWithLifecycle()
    var notificationsEnabled by remember { mutableStateOf(true) }

    var showThemeSheet by remember { mutableStateOf(false) }
    var showPrivacySheet by remember { mutableStateOf(false) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        ScreensHeader(
            title = "تنظیمات",
            onBackClick = {
                navController.popBackStack()
            }
        )

        SettingsSection(title = "ظاهر برنامه") {

            SettingsItem(
                title = "حالت نمایش",
                subtitle = when (themeMode) {
                    ThemeMode.LIGHT -> "روشن"
                    ThemeMode.DARK -> "تاریک"
                    ThemeMode.SYSTEM -> "خودکار (سیستم)"
                },
                icon = Icons.Rounded.Edit,
                onClick = { showThemeSheet = true }
            )

            Divider(modifier = Modifier.padding(horizontal = 18.dp))

            SettingsSwitchItem(
                title = "اعلان‌ها",
                subtitle = "دریافت اعلان‌های برنامه",
                icon = Icons.Rounded.Notifications,
                checked = notificationsEnabled,
                onCheckedChange = {
                    notificationsEnabled = it
                }
            )
        }

        SettingsSection(title = "حریم خصوصی و داده‌ها") {

            SettingsItem(
                title = "پاک کردن کش",
                subtitle = "حذف فایل‌های موقت برنامه",
                icon = Icons.Rounded.Delete,
                onClick = { Toast.makeText(context, "پاک شد.", Toast.LENGTH_SHORT).show() }
            )

            Divider(modifier = Modifier.padding(horizontal = 18.dp))

            SettingsItem(
                title = "قوانین و حریم خصوصی",
                subtitle = "مشاهده شرایط استفاده و حریم خصوصی",
                icon = Icons.Rounded.Warning,
                onClick = { showPrivacySheet = true }
            )
        }

        SettingsSection(title = "درباره") {

            SettingsItem(
                title = "درباره ما",
                subtitle = "معرفی مجموعه و اطلاعات برند",
                icon = Icons.Rounded.Info,
                onClick = { navController.navigate(About) }
            )

            Divider(modifier = Modifier.padding(horizontal = 18.dp))

            SettingsItem(
                title = "نسخه برنامه",
                subtitle = "${BusinessInfo.appVersion} (${BusinessInfo.buildNumber})",
                icon = Icons.Rounded.Star,
                onClick = { }
            )
        }

        Spacer(modifier = Modifier.height(8.dp))
    }

    if (showThemeSheet) {
        ThemeBottomSheet(
            current = themeMode,
            onSelect = {
                viewModel.setThemeMode(it)
                showThemeSheet = false
            },
            onDismiss = {
                showThemeSheet = false
            }
        )
    }

    if (showPrivacySheet) {
        PrivacyBottomSheet(
            onDismiss = {
                showPrivacySheet = false
            }
        )
    }
}