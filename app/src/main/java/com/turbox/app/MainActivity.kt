package com.turbox.app

import android.app.Activity
import android.app.ActivityManager
import android.content.Context
import android.os.BatteryManager
import android.os.Build
import android.os.Bundle
import android.os.PowerManager
import android.content.pm.PackageManager
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import rikka.shizuku.Shizuku

private val Bg = Color(0xFF080D18)
private val Panel = Color(0xFF141F32)
private val Cyan = Color(0xFF43E2D3)
private val Muted = Color(0xFF9BA9C0)
private const val SHIZUKU_REQUEST_CODE = 7102

class MainActivity : ComponentActivity() {
    private val shizukuState = mutableStateOf("Kontrol edilmedi")
    private val shizukuUid = mutableStateOf<Int?>(null)
    private val permissionListener = Shizuku.OnRequestPermissionResultListener { requestCode, grantResult ->
        if (requestCode == SHIZUKU_REQUEST_CODE) refreshShizukuState()
    }
    private val binderListener = Shizuku.OnBinderReceivedListener { refreshShizukuState() }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Shizuku.addRequestPermissionResultListener(permissionListener)
        Shizuku.addBinderReceivedListenerSticky(binderListener)
        refreshShizukuState()
        setContent { TurboXApp(this, shizukuState.value, shizukuUid.value, ::requestShizukuPermission) }
    }

    override fun onResume() {
        super.onResume()
        refreshShizukuState()
    }

    override fun onDestroy() {
        Shizuku.removeRequestPermissionResultListener(permissionListener)
        Shizuku.removeBinderReceivedListener(binderListener)
        super.onDestroy()
    }

    private fun requestShizukuPermission() {
        try {
            if (!Shizuku.pingBinder()) {
                shizukuState.value = "Shizuku servisi çalışmıyor"
                return
            }
            if (Shizuku.checkSelfPermission() == PackageManager.PERMISSION_GRANTED) {
                refreshShizukuState()
            } else {
                Shizuku.requestPermission(SHIZUKU_REQUEST_CODE)
            }
        } catch (_: Exception) {
            shizukuState.value = "Shizuku kullanılamıyor"
        }
    }

    private fun refreshShizukuState() {
        try {
            if (!Shizuku.pingBinder()) {
                shizukuState.value = "Bağlı değil"
                shizukuUid.value = null
            } else if (Shizuku.checkSelfPermission() == PackageManager.PERMISSION_GRANTED) {
                val uid = Shizuku.getUid()
                shizukuUid.value = uid
                shizukuState.value = if (uid == 0) "Bağlı · Root" else "Bağlı · ADB"
            } else {
                shizukuUid.value = null
                shizukuState.value = "Servis açık · izin bekleniyor"
            }
        } catch (_: Exception) {
            shizukuState.value = "Durum okunamadı"
            shizukuUid.value = null
        }
    }
}

@Composable
private fun TurboXApp(activity: Activity, shizukuStatus: String, shizukuUid: Int?, onShizukuRequest: () -> Unit) {
    var before by remember { mutableStateOf("") }
    var after by remember { mutableStateOf("") }
    var sustained by remember { mutableStateOf(false) }
    val memory = remember { readMemory(activity) }
    val batteryTemp = remember { readBatteryTemperature(activity) }
    val thermal = remember { readThermalStatus(activity) }
    val refresh = remember { activity.windowManager.defaultDisplay.refreshRate.toInt().toString() }
    val soc = if (Build.VERSION.SDK_INT >= 31) Build.SOC_MODEL.ifBlank { "Bilinmiyor" } else "Android tarafından sunulmuyor"

    MaterialTheme(colorScheme = darkColorScheme(primary = Cyan, background = Bg, surface = Panel, onPrimary = Bg)) {
        Column(Modifier.fillMaxSize().background(Bg).verticalScroll(rememberScrollState()).padding(20.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
            Text("TURBOX", color = Cyan, fontSize = 14.sp, fontWeight = FontWeight.Black, letterSpacing = 3.sp)
            Text("Oyun performans merkezi", color = Color.White, fontSize = 27.sp, fontWeight = FontWeight.Bold)
            Text("Önce ölç. Sonra güvenli ayarları dene.", color = Muted)
            InfoCard("Cihaz durumu") {
                InfoLine("Android", Build.VERSION.RELEASE)
                InfoLine("İşlemci modeli", soc)
                InfoLine("Bellek boşta", memory)
                InfoLine("Pil sıcaklığı", batteryTemp)
                InfoLine("Termal durum", thermal)
                InfoLine("Ekran yenileme", "$refresh Hz")
            }
            InfoCard("Sürdürülebilir performans") {
                Text("Android'in desteklediği sürekli performans isteği. Cihaz desteklemiyorsa etkisi olmayabilir; frekansları zorlamaz.", color = Muted, fontSize = 13.sp)
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Text(if (sustained) "Mod açık" else "Mod kapalı", color = Color.White, fontWeight = FontWeight.SemiBold)
                    Switch(checked = sustained, onCheckedChange = { enabled ->
                        sustained = enabled
                        if (Build.VERSION.SDK_INT >= 24) activity.window.setSustainedPerformanceMode(enabled)
                        else sustained = false
                    })
                }
            }
            InfoCard("Shizuku / Root bağlantısı") {
                InfoLine("Bağlantı", shizukuStatus)
                InfoLine("Yetki kimliği", shizukuUid?.toString() ?: "—")
                Button(onClick = onShizukuRequest, modifier = Modifier.fillMaxWidth()) { Text("Shizuku iznini kontrol et / iste") }
                Text("Shizuku, ADB veya root yetkisiyle çalışabilir. ADB yetkisi root değildir. TurboX bu sürümde bağlantı ve yetki durumunu kontrol eder; ayrıcalıklı CPU/GPU komutu çalıştırmaz.", color = Muted, fontSize = 12.sp)
            }
            InfoCard("CPU / GPU") {
                InfoLine("CPU modeli", soc)
                InfoLine("GPU frekansı", "Bu cihazda henüz okunmuyor")
                Text("Üreticiye özel arayüz doğrulanmadan frekans değişikliği yapılmaz. Isı korumaları devre dışı bırakılmaz.", color = Muted, fontSize = 12.sp)
            }
            InfoCard("FPS karşılaştırması") {
                Text("Aynı oyun, aynı grafik ayarı ve benzer sıcaklıkta ölçtüğün değerleri gir.", color = Muted, fontSize = 13.sp)
                OutlinedTextField(value = before, onValueChange = { before = it.filter(Char::isDigit).take(3) }, label = { Text("Önceki FPS") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = after, onValueChange = { after = it.filter(Char::isDigit).take(3) }, label = { Text("Sonraki FPS") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                val delta = (after.toIntOrNull() ?: 0) - (before.toIntOrNull() ?: 0)
                if (before.isNotBlank() && after.isNotBlank()) Text("Fark: ${if (delta > 0) "+" else ""}$delta FPS", color = if (delta > 0) Cyan else Color.White, fontWeight = FontWeight.Bold)
                Text("Manuel test kaydıdır; otomatik oyun FPS ölçümü henüz eklenmedi.", color = Muted, fontSize = 12.sp)
            }
            InfoCard("Güvenlik") {
                Text("TurboX aşırı hız aşırtma yapmaz. Isı yükselmesi, kararsızlık ve pil tüketimi performansı düşürebilir. Her cihazda CPU/GPU kontrolü mümkün değildir.", color = Muted, fontSize = 13.sp)
            }
            Text("TurboX 0.3.0 · Android 8.0+", color = Muted, fontSize = 11.sp, modifier = Modifier.align(Alignment.CenterHorizontally))
        }
    }
}

@Composable
private fun InfoCard(title: String, content: @Composable ColumnScope.() -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(9.dp)) {
        Text(title, color = Cyan, fontWeight = FontWeight.Bold)
        Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(18.dp), modifier = Modifier.fillMaxWidth()) {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(9.dp), content = content)
        }
    }
}

@Composable
private fun InfoLine(label: String, value: String) {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(label, color = Muted, fontSize = 13.sp)
        Text(value, color = Color.White, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
    }
}

private fun readMemory(context: Context): String {
    val manager = context.getSystemService(Context.ACTIVITY_SERVICE) as ActivityManager
    val info = ActivityManager.MemoryInfo()
    manager.getMemoryInfo(info)
    return "${info.availMem / (1024 * 1024)} MB boş"
}

private fun readBatteryTemperature(context: Context): String {
    val battery = context.registerReceiver(null, android.content.IntentFilter(android.content.Intent.ACTION_BATTERY_CHANGED))
    val raw = battery?.getIntExtra(BatteryManager.EXTRA_TEMPERATURE, -1) ?: -1
    return if (raw > 0) "%.1f °C".format(raw / 10f) else "Bilinmiyor"
}

private fun readThermalStatus(context: Context): String {
    if (Build.VERSION.SDK_INT < Build.VERSION_CODES.Q) return "Bu Android sürümünde yok"
    val power = context.getSystemService(Context.POWER_SERVICE) as PowerManager
    return when (power.currentThermalStatus) {
        PowerManager.THERMAL_STATUS_NONE -> "Normal"
        PowerManager.THERMAL_STATUS_LIGHT -> "Hafif"
        PowerManager.THERMAL_STATUS_MODERATE -> "Orta"
        PowerManager.THERMAL_STATUS_SEVERE -> "Yüksek"
        PowerManager.THERMAL_STATUS_CRITICAL -> "Kritik"
        PowerManager.THERMAL_STATUS_EMERGENCY -> "Acil"
        PowerManager.THERMAL_STATUS_SHUTDOWN -> "Kapanma riski"
        else -> "Bilinmiyor"
    }
}
