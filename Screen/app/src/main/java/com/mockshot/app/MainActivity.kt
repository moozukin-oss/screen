package com.mockshot.app

import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {

    private var overlayPermissionGranted by mutableStateOf(false)

    private val overlayPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) {
        checkOverlayPermission()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        checkOverlayPermission()

        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    MainScreen(
                        overlayGranted = overlayPermissionGranted,
                        onRequestOverlay = { requestOverlayPermission() },
                        onStartService = { startFloatingService() },
                        onStopService = { stopFloatingService() }
                    )
                }
            }
        }
    }

    override fun onResume() {
        super.onResume()
        checkOverlayPermission()
    }

    private fun checkOverlayPermission() {
        overlayPermissionGranted = PermissionHelper.hasOverlayPermission(this)
    }

    private fun requestOverlayPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            if (!Settings.canDrawOverlays(this)) {
                val intent = Intent(
                    Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                    Uri.parse("package:$packageName")
                )
                overlayPermissionLauncher.launch(intent)
            }
        }
    }

    private fun startFloatingService() {
        if (overlayPermissionGranted) {
            val intent = Intent(this, FloatingButtonService::class.java)
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                startForegroundService(intent)
            } else {
                startService(intent)
            }
        }
    }

    private fun stopFloatingService() {
        val intent = Intent(this, FloatingButtonService::class.java)
        stopService(intent)
    }
}

@Composable
fun MainScreen(
    overlayGranted: Boolean,
    onRequestOverlay: () -> Unit,
    onStartService: () -> Unit,
    onStopService: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "MockShot", style = MaterialTheme.typography.headlineLarge)
        Spacer(modifier = Modifier.height(32.dp))

        Text(
            text = "다른 앱 위에 표시 권한: ${if (overlayGranted) "허용됨" else "필요"}",
            style = MaterialTheme.typography.bodyLarge
        )
        Text(
            text = "화면 캡처 권한: 아직 준비 전",
            style = MaterialTheme.typography.bodyLarge
        )
        Spacer(modifier = Modifier.height(24.dp))

        if (!overlayGranted) {
            Text(
                text = "플로팅 버튼을 띄우려면 다른 앱 위에 표시 권한이 필요합니다.",
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier.padding(bottom = 16.dp)
            )
        }

        Button(
            onClick = onRequestOverlay,
            modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)
        ) {
            Text("다른 앱 위에 표시 권한 요청")
        }

        Button(
            onClick = onStartService,
            enabled = overlayGranted,
            modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)
        ) {
            Text("플로팅 버튼 시작")
        }

        Button(
            onClick = onStopService,
            modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)
        ) {
            Text("플로팅 버튼 중지")
        }
    }
}
