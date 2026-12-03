package com.example.mydatasiswaa.uicontroller

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.mydatasiswaa.uicontroller.route.DestinasiDetail
import com.example.mydatasiswaa.uicontroller.route.DestinasiEdit
import com.example.mydatasiswaa.uicontroller.route.DestinasiEntry
import com.example.mydatasiswaa.uicontroller.route.DestinasiHome
import com.example.mydatasiswaa.view.DetailSiswaScreen
import com.example.mydatasiswaa.view.EditSiswaScreen
import com.example.mydatasiswaa.view.EntrySiswaScreen
import com.example.mydatasiswaa.view.HomeScreen

@Composable
fun DataSiswaApp(
    navController: NavHostController = rememberNavController(),
    modifier: Modifier = Modifier
) {
    HostNavigasi(navController = navController)
}

