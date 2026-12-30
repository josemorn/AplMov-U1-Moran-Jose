package com.example.mesaya

import android.app.Application
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.mesaya.data.ReservasEnMemoria
import com.example.mesaya.presentation.PantallaReservas
import com.example.mesaya.presentation.ReservasViewModel

class MesaYaApp : Application() {
    val repositorio by lazy { ReservasEnMemoria() }
}

class MainActivity : ComponentActivity() {
    private val vm: ReservasViewModel by viewModels {
        viewModelFactory { initializer { ReservasViewModel((application as MesaYaApp).repositorio) } }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d("MesaYa", "onCreate")
        setContent { PantallaReservas(vm) }
    }

    override fun onResume() { super.onResume(); Log.d("MesaYa", "onResume") }
    override fun onPause() { Log.d("MesaYa", "onPause"); super.onPause() }
}
