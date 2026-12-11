package com.tempelat.template

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.KeyboardArrowDown
import androidx.compose.material.icons.rounded.KeyboardArrowUp
import androidx.compose.material3.FabPosition
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SmallFloatingActionButton
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.rememberNavController
import com.example.jade.presentation.aa_Navigation.Navigation
import com.tempelat.template.domain.model.BusinessInfo
import com.tempelat.template.presentation.components.bottom_navigation_C.BottomBar
import com.tempelat.template.presentation.components.Splash
import com.tempelat.template.presentation.components.SplashConfig
import com.tempelat.template.presentation.components.setting_C.ThemeMode
import com.tempelat.template.presentation.screens.settings.Setting_ViewModel
import com.tempelat.template.ui.theme.TemplateTheme
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.delay
import android.Manifest
import android.os.Build
import android.util.Log
import androidx.activity.compose.BackHandler
import androidx.core.app.ActivityCompat
import com.google.firebase.messaging.FirebaseMessaging
import com.tempelat.template.presentation.components.dialoges.ExitAppDialog

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            ActivityCompat.requestPermissions(
                this,
                arrayOf(Manifest.permission.POST_NOTIFICATIONS),
                1001
            )
        }

        setContent {
            FirebaseMessaging.getInstance().token.addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    Log.d("FCM_TOKEN", task.result)
                }
            }

            var showSplash by remember { mutableStateOf(true) }
            var showExitDialog by remember { mutableStateOf(false) }
            val viewModel: Setting_ViewModel = hiltViewModel()
            val themeMode by viewModel.themeMode.collectAsState()

            val darkTheme = when (themeMode) {
                ThemeMode.SYSTEM -> isSystemInDarkTheme()
                ThemeMode.LIGHT -> false
                ThemeMode.DARK -> true
            }

            LaunchedEffect(Unit) {
                delay(1800)
                showSplash = false
            }

            BackHandler {
                showExitDialog = true
            }

            TemplateTheme(darkTheme = darkTheme) {
                val navController = rememberNavController()
                val bottomBarVisible = rememberSaveable { mutableStateOf(true) }

                if (showSplash) {
                    Splash(
                        config = SplashConfig(
                            logo = BusinessInfo.logo,
                            title = BusinessInfo.businessName,
                            slogan = BusinessInfo.slogan
                        )
                    )
                } else {
                    Scaffold(
                        containerColor = MaterialTheme.colorScheme.background,
                        contentWindowInsets = WindowInsets(0),
                        bottomBar = {
                            AnimatedVisibility(visible = bottomBarVisible.value) {
                                BottomBar(navController = navController)
                            }
                        },
                        floatingActionButtonPosition = FabPosition.End
                    ) { padding ->
                        Box(
                            modifier = Modifier.padding(padding)
                        ) {
                            Navigation(navController)
                            SmallFloatingActionButton(
                                modifier = Modifier
                                    .align(Alignment.BottomEnd)
                                    .navigationBarsPadding()
                                    .padding(end = 16.dp, bottom = 65.dp),
                                onClick = {
                                    bottomBarVisible.value = !bottomBarVisible.value
                                }
                            ) {
                                Icon(
                                    imageVector = if (bottomBarVisible.value)
                                        Icons.Rounded.KeyboardArrowDown
                                    else
                                        Icons.Rounded.KeyboardArrowUp,
                                    contentDescription = null
                                )
                            }
                        }
                    }
                    if (showExitDialog) {
                        ExitAppDialog(
                            onConfirm = {
                                showExitDialog = false
                                finish()
                            },
                            onDismiss = {
                                showExitDialog = false
                            }
                        )
                    }
                }
            }
        }
    }
}