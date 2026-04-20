package com.tecsup.expcomponents

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.material3.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MainScreen()
        }
    }
}


// contenedores

@Preview(showBackground = true)
@Composable
fun LazyColumnExample() {
    LazyColumn { items(5) { Text("Item $it") } }
}

@Preview(showBackground = true)
@Composable
fun LazyRowExample() {
    LazyRow { items(5) { Text("Item $it") } }
}

@Preview(showBackground = true)
@Composable
fun GridExample() {
    LazyVerticalGrid(columns = GridCells.Fixed(2)) {
        items(6) { Text("Grid $it", modifier = Modifier.padding(8.dp)) }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Preview(showBackground = true)
@Composable
fun ScaffoldExample() {
    Scaffold(
        topBar = { TopAppBar(title = { Text("Top") }) }
    ) {
        Text("Contenido", modifier = Modifier.padding(it))
    }
}

@Preview(showBackground = true)
@Composable
fun SurfaceExample() {
    Surface { Text("Surface", modifier = Modifier.padding(16.dp)) }
}

@OptIn(ExperimentalMaterial3Api::class)
@Preview(showBackground = true)
@Composable
fun ChipExample() {
    AssistChip(onClick = {}, label = { Text("Chip") })
}


// controles


@Preview(showBackground = true)
@Composable
fun CheckboxExample() {
    Checkbox(true, {})
}

@Preview(showBackground = true)
@Composable
fun FABExample() {
    FloatingActionButton(onClick = {}) {
        Icon(Icons.Default.Home, contentDescription = null)
    }
}

@Preview(showBackground = true)
@Composable
fun ButtonExample() {
    Button(onClick = {}) {
        Text("Botón")
    }
}

@Preview(showBackground = true)
@Composable
fun ImageExample() {
    Image(
        painter = painterResource(android.R.drawable.ic_menu_gallery),
        contentDescription = null
    )
}

@Preview(showBackground = true)
@Composable
fun ProgressBarExample() {
    CircularProgressIndicator()
}

@Preview(showBackground = true)
@Composable
fun RadioButtonExample() {
    RadioButton(true, {})
}

@Preview(showBackground = true)
@Composable
fun SliderExample() {
    Slider(value = 0.5f, onValueChange = {})
}

@Preview(showBackground = true)
@Composable
fun SpacerExample() {
    Column {
        Text("Arriba")
        Spacer(modifier = Modifier.height(20.dp))
        Text("Abajo")
    }
}

@Preview(showBackground = true)
@Composable
fun SwitchExample() {
    Switch(true, {})
}

@OptIn(ExperimentalMaterial3Api::class)
@Preview(showBackground = true)
@Composable
fun TopBarExample() {
    TopAppBar(title = { Text("TopBar") })
}


// las otras xd


@Preview(showBackground = true)
@Composable
fun BottomNavigationExample() {
    NavigationBar {
        NavigationBarItem(
            selected = true,
            onClick = {},
            icon = { Icon(Icons.Default.Home, null) }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun DialogExample() {
    Dialog(onDismissRequest = {}) {
        Surface {
            Text("Dialog", modifier = Modifier.padding(16.dp))
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DividerExample() {
    HorizontalDivider()
}

@Preview(showBackground = true)
@Composable
fun DropdownExample() {
    DropdownMenu(
        expanded = true,
        onDismissRequest = {}
    ) {
        DropdownMenuItem(
            text = { Text("Opción") },
            onClick = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
fun NavigationRailExample() {
    NavigationRail {
        NavigationRailItem(
            selected = true,
            onClick = {},
            icon = { Icon(Icons.Default.Home, null) }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun OutlinedTextFieldExample() {
    OutlinedTextField(
        value = "",
        onValueChange = {},
        label = { Text("Texto") }
    )
}

@Preview(showBackground = true)
@Composable
fun SnackbarExample() {
    Snackbar { Text("Mensaje") }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen() {

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Explorar Componentes! ") }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = {}) {
                Text("+")
            }
        }
    ) { padding ->

        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
        ) {

            item {
                Text(
                    "Contenedores",
                    modifier = Modifier.padding(16.dp)
                )
            }

            item { LazyColumnExample() }
            item { LazyRowExample() }
            item { GridExample() }
            item { SurfaceExample() }
            item { ChipExample() }

            item {
                Text(
                    "Controles",
                    modifier = Modifier.padding(16.dp)
                )
            }

            item { ButtonExample() }
            item { CheckboxExample() }
            item { SwitchExample() }
            item { SliderExample() }
            item { RadioButtonExample() }
            item { OutlinedTextFieldExample() }

            item {
                Text(
                    "Otros",
                    modifier = Modifier.padding(16.dp)
                )
            }

            item { BottomNavigationExample() }
            item { NavigationRailExample() }
            item { SnackbarExample() }
            item { TabRowExample() }

            item {
                Spacer(modifier = Modifier.height(50.dp))
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TabRowExample() {
    TabRow(selectedTabIndex = 0) {
        Tab(
            selected = true,
            onClick = {},
            text = { Text("Tab 1") }
        )
        Tab(
            selected = false,
            onClick = {},
            text = { Text("Tab 2") }
        )
    }
}