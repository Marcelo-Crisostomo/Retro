package com.duoc.android_libros_app
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.duoc.android_libros_app.model.Libro
import com.duoc.android_libros_app.network.ApiService
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class MainViewModel : ViewModel() {

    private val _libros = MutableStateFlow<List<Libro>>(emptyList())
    val libros: StateFlow<List<Libro>> = _libros

    private val retrofit = Retrofit.Builder()
        .baseUrl("https://backend-ms-v.onrender.com/") // ✅ termina en "/"
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    private val api = retrofit.create(ApiService::class.java)

    init {
        cargarLibros()
    }

    fun cargarLibros() {
        viewModelScope.launch {
            try {
                val resultado = api.getLibros()
                _libros.value = resultado
            } catch (e: Exception) {
                _libros.value = listOf(Libro(0, "Error: ${e.message}", ""))
            }
        }
    }
}
