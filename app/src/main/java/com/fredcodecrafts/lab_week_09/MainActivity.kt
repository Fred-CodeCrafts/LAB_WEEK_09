package com.fredcodecrafts.lab_week_09

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardOptions
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.fredcodecrafts.lab_week_09.ui.theme.Lab_Week_09Theme
import com.fredcodecrafts.lab_week_09.ui.theme.OnBackgroundTitleText
import com.fredcodecrafts.lab_week_09.ui.theme.OnBackgroundItemText
import com.fredcodecrafts.lab_week_09.ui.theme.PrimaryTextButton

data class Item(val name: String)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Lab_Week_09Theme {
                var inputField by remember { mutableStateOf(Item("")) }
                var listData by remember { mutableStateOf(listOf<Item>()) }

                val onInputValueChange: (String) -> Unit = {
                    inputField = inputField.copy(name = it)
                }

                val onButtonClick: () -> Unit = {
                    if (inputField.name.isNotBlank()) {
                        listData = listData + Item(inputField.name)
                        inputField = Item("")
                    }
                }

                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    LazyColumn {
                        item {
                            Column(
                                modifier = Modifier
                                    .padding(16.dp)
                                    .fillMaxSize(),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                OnBackgroundTitleText(
                                    text = stringResource(id = R.string.enter_item)
                                )

                                TextField(
                                    value = inputField.name,
                                    onValueChange = { onInputValueChange(it) },
                                    keyboardOptions = KeyboardOptions(
                                        keyboardType = KeyboardType.Text
                                    ),
                                    modifier = Modifier.fillMaxWidth()
                                )

                                PrimaryTextButton(
                                    text = stringResource(id = R.string.button_click)
                                ) {
                                    onButtonClick()
                                }
                            }
                        }

                        items(listData) { item ->
                            Column(
                                modifier = Modifier
                                    .padding(vertical = 4.dp)
                                    .fillMaxSize(),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                OnBackgroundItemText(text = item.name)
                            }
                        }
                    }
                }
            }
        }
    }
}
