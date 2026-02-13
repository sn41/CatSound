package com.example.music

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.music.ui.theme.MusicTheme


import android.media.SoundPool
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MusicTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    CatSoundScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun CatSoundScreen(modifier: Modifier = Modifier) {
    val context = LocalContext.current

    // 1. Создаем SoundPool
    // maxStreams = 5 означает, что одновременно может звучать до 5 "мяу"
    val soundPool = remember {
        SoundPool.Builder()
            .setMaxStreams(5)
            .build()
    }

    // 2. Загружаем звук и храним его ID
    // SoundPool загружает файлы асинхронно, нам нужен ID, чтобы потом воспроизвести
    var soundId by remember { mutableIntStateOf(0) }

    LaunchedEffect(Unit) {
        // load возвращает ID звука (например, 1).
        // priority = 1 (приоритет загрузки)
        soundId = soundPool.load(context, R.raw.meow, 1)
    }

    // 3. Очистка памяти (Обязательно!)
    DisposableEffect(Unit) {
        onDispose {
            soundPool.release()
        }
    }

    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Нажми на кнопку!", fontSize = 24.sp)

        Spacer(modifier = Modifier.height(32.dp))

        // Кнопка-Сэмплер
        Button(
            onClick = {
                // Параметры play:
                // soundID: ID загруженного звука
                // leftVolume, rightVolume: Громкость (от 0.0 до 1.0)
                // priority: Приоритет потока (0 - самый низкий)
                // loop: Зацикливание (0 = нет, -1 = бесконечно)
                // rate: Скорость (1.0 = норма, 2.0 = бурундук, 0.5 = замедленно)

                if (soundId != 0) { // Проверка, что звук загрузился
                    soundPool.play(soundId, 1f, 1f, 0, 0, 1f)
                }
            },
            shape = CircleShape,
            modifier = Modifier.size(150.dp),
            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
        ) {
            Text("МЯУ!", fontSize = 30.sp)
        }
    }
}
