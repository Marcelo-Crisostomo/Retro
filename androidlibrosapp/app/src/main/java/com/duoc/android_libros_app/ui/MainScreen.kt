package com.duoc.android_libros_app.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.duoc.android_libros_app.MainViewModel
import com.duoc.android_libros_app.model.Libro
import com.duoc.android_libros_app.network.ApiService
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import kotlinx.coroutines.*

@Composable
fun MainScreen(viewModel: MainViewModel) {
    var libros by remember { mutableStateOf(listOf<Libro>()) }

    LaunchedEffect(true) {
        val retrofit = Retrofit.Builder()
            .baseUrl("https://backend-ms-v.onrender.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
        val api = retrofit.create(ApiService::class.java)
        libros = api.getLibros()
    }

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Lista de Libros", style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(10.dp))
        libros.forEach {
            Text("- ${it.titulo} --- (${it.autor})")
        }
    }
}
