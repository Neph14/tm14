package com.utama.myinventory

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DaftarBarangScreen(onBarangClick: (Int) -> Unit) {
    var listBarang by remember { mutableStateOf<List<Barang>>(emptyList()) }

    LaunchedEffect(Unit) {
        // Menggunakan data palsu terlebih dahulu
//        listBarang = MockData.listBarangToko

        try {
            val response = ApiService.create().getDaftarBarang()
            if (response.success) {
                listBarang = response.data
            } else {
                // Jika PHP mengirim success = false
                android.util.Log.e("INVENTORI_ERROR", "Respon PHP gagal: ${response.message}")
            }
        } catch (e: Exception) {
            // INI KUNCINYA: Mencetak error jaringan atau error struktur data ke Logcat
            android.util.Log.e("INVENTORI_ERROR", "Terjadi kegagalan koneksi/data!", e)
        }
    }

    Scaffold(
        topBar = { TopAppBar(title = { Text("Inventori Toko") }) }
    ) { paddingValues ->
        LazyColumn(modifier = Modifier.padding(paddingValues)) {
            items(listBarang) { barang ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp)
                        // UPDATE DI BARIS INI: Tambahkan ?: 0
                        .clickable { onBarangClick(barang.id ?: 0) }
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        // Gunakan operator elvis juga untuk teks agar aman dari null
                        Text(text = barang.nama_barang ?: "Tanpa Nama", style = MaterialTheme.typography.titleLarge)
                        Text(text = "Kategori: ${barang.kategori ?: "-"}", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.secondary)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(text = "Stok: ${barang.stok ?: 0} | Rp ${barang.harga ?: 0}", style = MaterialTheme.typography.bodyLarge)
                    }
                }
            }
        }
    }
}