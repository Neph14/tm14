package com.utama.myinventory

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailBarangScreen(barangId: Int, onBack: () -> Unit) {
    var barang by remember { mutableStateOf<Barang?>(null) }

    LaunchedEffect(barangId) {
//        barang = MockData.listBarangToko.find { it.id == barangId }

       try {
        val response = ApiService.create().getDetailBarang(barangId)
        if (response.success) {
            barang = response.data // Ambil data objek barang di dalam wrapper PHP
        }
    } catch (e: Exception) {
        e.printStackTrace()
    }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Detail Barang") },
                navigationIcon = {
                    Button(onClick = onBack) { Text("Kembali") }
                }
            )
        }
    ) { paddingValues ->
        barang?.let { data ->
            Column(
                modifier = Modifier
                    .padding(paddingValues)
                    .padding(16.dp)
                    .fillMaxSize()
            ) {
                Text(text = data.nama_barang ?: "Tanpa Nama", style = MaterialTheme.typography.headlineMedium)
                Text(text = "Kategori: ${data.kategori ?: "-"}", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.secondary)

                Spacer(modifier = Modifier.height(16.dp))

                Text(text = "Harga: Rp ${data.harga ?: 0}", style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.primary)
                Text(text = "Stok Gudang: ${data.stok ?: 0} unit", style = MaterialTheme.typography.bodyLarge)
            }
        } ?: Box(modifier = Modifier.fillMaxSize()) {
            CircularProgressIndicator(modifier = Modifier.padding(16.dp))
        }
    }
}