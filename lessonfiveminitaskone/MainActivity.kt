package com.example.lessonfiveminitaskone

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.lessonfiveminitaskone.ui.theme.LESSONFIVEMINITASKONETheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LESSONFIVEMINITASKONETheme() {
                StartView()
            }
        }
    }
}
@Composable
fun StartView() {
    val navHostController = rememberNavController()

    NavHost(
        navController = navHostController,
        startDestination = "StartView",
        modifier = Modifier.fillMaxSize()
    ) {
        composable("StartView") {
            Greeting(
                navHostController = navHostController
            )
        }
        composable("BigTextPage") {
            Column {
                Text("\n")
                Text("\n")
                Text("\n")
                Text("And this string will become the top")
                Text("If you press the button this string will become at the bottom")
            }
        }
    }
}
@Composable
fun Greeting(navHostController: NavHostController, modifier: Modifier = Modifier) {
    Column {
        Text("\n")
        Text("\n")
        Text("\n")
        Text("If you press the button this string will become at the bottom")
        Text("And this string will become the top")
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Button(
                onClick = {
                    navHostController.navigate("BigTextPage")
                }
            ) {
                Text(text = "Make the string reverse")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    LESSONFIVEMINITASKONETheme() {
        Greeting(
            navHostController = rememberNavController()
        )
    }
}