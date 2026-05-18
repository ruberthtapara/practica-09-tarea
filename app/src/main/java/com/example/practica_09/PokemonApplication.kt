package com.example.practica_09

import android.app.Application
import com.example.practica_09.data.AppContainer
import com.example.practica_09.data.DefaultAppContainer

class PokemonApplication : Application() {
    lateinit var container: AppContainer
    override fun onCreate() {
        super.onCreate()
        container = DefaultAppContainer()
    }
}
