package com.example.egovapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.egovapplication.ui.theme.EgovApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            EgovApplicationTheme {
                // Используем Scaffold, чтобы добавить структуру
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    // Вызываем функцию, которая создаст список
                    MenuList(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun MenuList(modifier: Modifier = Modifier) {
    // Создаём данные для списка
    val menuItems = listOf("Мои ЭЦП", "Адреса", "Личные документы", "Здоровье")

    // Используем LazyColumn для создания списка
    LazyColumn(modifier = modifier) {
        items(menuItems) { item ->
            // Для каждого элемента списка создаём текстовый блок
            Text(
                text = item,
                modifier = Modifier.padding(16.dp)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DefaultPreview() {
    EgovApplicationTheme {
        MenuList()
    }
}


