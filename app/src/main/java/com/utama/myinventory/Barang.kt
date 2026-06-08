package com.utama.myinventory

import com.google.gson.annotations.SerializedName

data class Barang(
    @SerializedName("id") val id: Int? = 0,
    @SerializedName("nama_barang") val nama_barang: String? = "",
    @SerializedName("kategori") val kategori: String? = "",
    @SerializedName("stok") val stok: Int? = 0,
    @SerializedName("harga") val harga: Int? = 0,
    @SerializedName("deskripsi") val deskripsi: String? = ""
)