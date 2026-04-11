package com.example.pr_intent

import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

private const val PHONE_NUMBER = "+74951234567"
private const val PHONE_DISPLAY = "+7 (495) 123-45-67"
private const val EMAIL = "contact@example.com"
private const val OFFICE_LAT = 60.0237
private const val OFFICE_LON = 30.2289
private const val OFFICE_LABEL = "Наш офис"

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                ContactBookScreen()
            }
        }
    }
}

@Composable
fun ContactBookScreen() {
    val context = LocalContext.current

    fun startIntentOrToast(intent: Intent, errorMessage: String) {
        val canHandle = intent.resolveActivity(context.packageManager) != null
        if (canHandle) {
            context.startActivity(intent)
        } else {
            Toast.makeText(context, errorMessage, Toast.LENGTH_SHORT).show()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp, vertical = 32.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Button(
            onClick = {
                val dialIntent = Intent(Intent.ACTION_DIAL).apply {
                    data = Uri.parse("tel:$PHONE_NUMBER")
                }
                startIntentOrToast(dialIntent, "Нет приложения для звонков")
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Позвонить")
        }

        Button(
            onClick = {
                val emailIntent = Intent(Intent.ACTION_SENDTO).apply {
                    data = Uri.parse("mailto:$EMAIL")
                    putExtra(Intent.EXTRA_SUBJECT, "Обращение")
                }
                startIntentOrToast(emailIntent, "Нет почтового приложения")
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Написать email")
        }

        Button(
            onClick = {
                val mapUri = Uri.parse("geo:$OFFICE_LAT,$OFFICE_LON?q=$OFFICE_LAT,$OFFICE_LON($OFFICE_LABEL)")
                val mapIntent = Intent(Intent.ACTION_VIEW, mapUri)
                startIntentOrToast(mapIntent, "Нет приложения карт")
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Показать офис на карте")
        }

        Button(
            onClick = {
                val sendIntent = Intent(Intent.ACTION_SEND).apply {
                    type = "text/plain"
                    putExtra(Intent.EXTRA_TEXT, "Контакт: $PHONE_DISPLAY, $EMAIL")
                }
                val chooserIntent = Intent.createChooser(sendIntent, "Поделиться контактом")
                startIntentOrToast(chooserIntent, "Нет приложения для отправки")
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Поделиться контактом")
        }
    }
}