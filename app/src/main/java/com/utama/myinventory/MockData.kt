package com.utama.myinventory

object MockData {
    val listBarangToko = listOf(
        Barang(
            id = 1,
            nama_barang = "Komputer",
            kategori = "Elektronik",
            stok = 10,
            harga = 8500000,
            deskripsi = "Laptop kantor"
        ),
        Barang(
            id = 2,
            nama_barang = "Printer Epson",
            kategori = "Elektronik",
            stok = 5,
            harga = 2500000,
            deskripsi = "Printer warna"
        ),
        Barang(
            id = 3,
            nama_barang = "Mouse Logitech",
            kategori = "Aksesoris",
            stok = 20,
            harga = 150000,
            deskripsi = "Mouse wireless"
        ),
        Barang(
            id = 4,
            nama_barang = "Keyboard mechanical",
            kategori = "Aksesoris",
            stok = 15,
            harga = 450000,
            deskripsi = "Keyboard gaming"
        )
    )
}