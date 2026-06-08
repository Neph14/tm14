package com.utama.myinventory

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()

                    NavHost(
                        navController = navController,
                        startDestination = "daftar_barang" // Halaman pertama kali dibuka
                    ) {
                        composable("daftar_barang") {
                            DaftarBarangScreen(
                                onBarangClick = { barangId ->
                                    // Pindah ke halaman detail sambil membawa ID barang yang diklik
                                    navController.navigate("detail_barang/$barangId")
                                }
                            )
                        }

                        composable(
                            route = "detail_barang/{barangId}",
                            arguments = listOf(navArgument("barangId") { type = NavType.IntType })
                        ) { backStackEntry ->
                            val barangId = backStackEntry.arguments?.getInt("barangId") ?: 0
                            DetailBarangScreen(
                                barangId = barangId,
                                onBack = { navController.popBackStack() }
                            )
                        }
                    }
                }
            }
        }
    }
}