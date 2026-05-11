package com.hariom.materialcomponents

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.hariom.materialcomponents.screens.Greeting
import com.hariom.materialcomponents.screens.bottomNav.BottomNavBar
import com.hariom.materialcomponents.screens.bottomNav.BottomNavBar2
import com.hariom.materialcomponents.screens.bottomNav.BottomNavBar3
import com.hariom.materialcomponents.screens.bottomNav.BottomNavBar4
import com.hariom.materialcomponents.screens.bottomNav.BottomNavBar5

sealed class Routes(val path: String){
    data object welcome : Routes("welcome")
    data object bottomNs1 : Routes("bottom_navs1")
    data object bottomNs2 : Routes("bottom_navs2")
    data object bottomNs3 : Routes("bottom_navs3")
    data object bottomNs4 : Routes("bottom_navs4")
    data object bottomNs5 : Routes("bottom_navs5")
}

@Composable
fun MainNav(modifier: Modifier = Modifier) {
    val navController = rememberNavController()



        NavHost(
            navController  = navController,
            startDestination = Routes.welcome.path,
        ){
            composable(Routes.welcome.path){ Greeting(navController = navController) }
            composable(Routes.bottomNs1.path){ BottomNavBar(navController = navController) }
            composable(Routes.bottomNs2.path){ BottomNavBar2(navController = navController) }
            composable(Routes.bottomNs3.path){ BottomNavBar3(navController = navController) }
            composable(Routes.bottomNs4.path){ BottomNavBar4(navController = navController) }
            composable(Routes.bottomNs5.path){ BottomNavBar5(navController = navController) }
        }





}