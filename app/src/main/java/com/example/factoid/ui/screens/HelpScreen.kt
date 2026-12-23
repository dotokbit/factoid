package com.example.factoid.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.outlined.AddCircleOutline
import androidx.compose.material.icons.outlined.GridView
import androidx.compose.material.icons.outlined.Lightbulb
import androidx.compose.material.icons.outlined.SaveAlt
import androidx.compose.material.icons.outlined.TouchApp
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HelpScreen(
    onBack: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Как пользоваться") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Назад"
                        )
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            HelpSectionCard(
                icon = Icons.Outlined.GridView,
                title = "Принцип матрешки",
                items = listOf(
                    "Доска — отдельное пространство под большую сферу жизни (Работа, Дом, Личные дела). \n Переключать и создавать доски можно в боковом меню. \n В базовой версии доступно до 2 досок, в Factoid Pro — без ограничений.",
                    "Группа — цветная рамка на доске, которая объединяет похожие блокноты по смыслу.",
                    "Блокнот — квадрат выбранного цвета. Внутри него видно превью ваших заметок.",
                    "Факт — короткий тезис до 60 (до 200 в pro-версии) символов без заголовков и лишнего шума."
                )
            )

            HelpSectionCard(
                icon = Icons.Outlined.AddCircleOutline,
                title = "Быстрый ввод и Хранилище",
                items = listOf(
                    "Нажмите «+» внизу экрана Доски, чтобы записать мысль за 3 секунды.",
                    "Если некогда выбирать блокнот — сохраните факт в «Хранилище», а разберете позже.",
                    "Внутри открытого блокнота своя кнопка «+» добавляет факт сразу в него."
                )
            )

            HelpSectionCard(
                icon = Icons.Outlined.TouchApp,
                title = "Главные жесты",
                items = listOf(
                    "Короткий тап по Блокноту — открывает все факты этого блокнота сеткой 3×3.",
                    "Прокрутка внутри квадрата — если текст факта не помещается целиком, просто прокрутите его пальцем внутри карточки.",
                    "Долгий тап по пустому месту Доски — создает новую Группу.",
                    "Долгий тап по Группе или Блокноту — открывает меню (переименовать, сменить цвет, добавить в группу или удалить).",
                    "Долгий тап по Факту — позволяет отредактировать текст, перенести в другой блокнот или отправить в «Корзину»."
                )
            )

            HelpSectionCard(
                icon = Icons.Outlined.SaveAlt,
                title = "Хранение и резервные копии",
                items = listOf(
                    "100% локально: все заметки лежат только в памяти телефона без интернета и регистрации.",
                    "Перед сменой смартфона зайдите в «Настройки» → «Экспорт данных» и сохраните JSON-файл со всей базой."
                )
            )

            HelpSectionCard(
                icon = Icons.Outlined.Lightbulb,
                title = "Полезный совет",
                items = listOf(
                    "Не пытайтесь рассортировать всё идеально сразу: сбрасывайте поток мыслей в «Хранилище», а раз в пару дней раскидывайте по цветным блокнотам."
                )
            )

            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}

@Composable
private fun HelpSectionCard(
    icon: ImageVector,
    title: String,
    items: List<String>
) {
    ElevatedCard(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.elevatedCardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(22.dp)
                )
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
            }

            items.forEach { bullet ->
                Text(
                    text = "• $bullet",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
