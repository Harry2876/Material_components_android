package com.hariom.materialcomponents.screens.bottomNav

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import androidx.navigation.NavHost
import com.hariom.materialcomponents.Routes

@Composable
fun BottomNavBar4(modifier: Modifier = Modifier, navController: NavController) {
    val currentPage = navController.currentDestination?.route
    println(currentPage)
    println(Routes.bottomNs1.path)

    Scaffold(
        bottomBar = {
            NavigationBar() {
                NavigationBarItem(
                    selected = false,
                    onClick = {navController.navigate(Routes.bottomNs1.path){
                        launchSingleTop = true
                    } },
                    label = {
                        Text("Screen 1")
                    },
                    icon = {
                        Icon(if (currentPage == Routes.bottomNs1.path)Icons.Default.Favorite else Icons.Default.FavoriteBorder, null)
                    }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = {navController.navigate(Routes.bottomNs2.path){
                        launchSingleTop = true
                    } },
                    label = {
                        Text("Screen 2")
                    },
                    icon = {
                        Icon(if (currentPage == Routes.bottomNs2.path)Icons.Default.Favorite else Icons.Default.FavoriteBorder, null)
                    }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = {navController.navigate(Routes.bottomNs3.path){
                        launchSingleTop = true
                    } },
                    label = {
                        Text("Screen 3")
                    },
                    icon = {
                        Icon(if (currentPage == Routes.bottomNs3.path)Icons.Default.Favorite else Icons.Default.FavoriteBorder, null)
                    }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = {navController.navigate(Routes.bottomNs4.path){
                        launchSingleTop = true
                    } },
                    label = {
                        Text("Screen 4")
                    },
                    icon = {
                        Icon(if (currentPage == Routes.bottomNs4.path)Icons.Default.Favorite else Icons.Default.FavoriteBorder, null)
                    }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = {navController.navigate(Routes.bottomNs5.path){
                        launchSingleTop = true
                    } },
                    label = {
                        Text("Screen 5")
                    },
                    icon = {
                        Icon(if (currentPage == Routes.bottomNs5.path)Icons.Default.Favorite else Icons.Default.FavoriteBorder, null)
                    }
                )
            }
        }
    ) { paddingValues ->
        Box(modifier = Modifier.fillMaxSize().padding(paddingValues),
            contentAlignment = Alignment.Center) {
            Text("Hello from Screen four")
        }
    }
}