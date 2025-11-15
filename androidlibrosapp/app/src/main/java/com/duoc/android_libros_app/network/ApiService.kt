package com.duoc.android_libros_app.network

import com.duoc.android_libros_app.model.Libro
import retrofit2.http.GET

interface ApiService {
    @GET("libros")
    suspend fun getLibros(): List<Libro>
}