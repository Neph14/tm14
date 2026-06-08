package com.utama.myinventory

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {
    // Memanggil barang.php (Daftar semua barang)
    @GET("barang.php")
    suspend fun getDaftarBarang(): ApiResponse<List<Barang>>

    // Memanggil barang.php?id=NOMOR (Detail barang)
    @GET("barang.php")
    suspend fun getDetailBarang(@Query("id") id: Int): ApiResponse<Barang>

    companion object {
        // SEMENTARA: Jika pake XAMPP & Emulator di laptop yang sama, gunakan IP ini:
        private const val BASE_URL = "http://10.0.2.2/myinventory/" // Sesuaikan nama folder di htdocs Anda

        fun create(): ApiService {
            return Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build()
                .create(ApiService::class.java)
        }
    }
}