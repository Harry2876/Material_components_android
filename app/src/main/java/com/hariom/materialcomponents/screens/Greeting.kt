package com.hariom.materialcomponents.screens

import android.graphics.Paint
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import com.hariom.materialcomponents.Routes

@Composable
fun Greeting(modifier: Modifier = Modifier, navController: NavController) {

    Scaffold(
    ) { paddingValues ->
        Box(modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues),
            contentAlignment = Alignment.Center) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("Hello!! Let's Explore all Material Design Components")
                Button(
                    onClick = {
                        navController.navigate(Routes.bottomNs1.path) {
                            popUpTo(Routes.welcome.path)
                        }
                    },

                    ) {
                    Text("Get Started")
                }
            }
        }
    }
}
