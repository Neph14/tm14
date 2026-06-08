package com.utama.myinventory

// Kelas ini bertugas mendeteksi struktur '{ "success": true, "message": "OK", "data": ... }'
data class ApiResponse<T>(
    val success: Boolean,
    val message: String,
    val data: T
)