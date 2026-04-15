package com.example.watchgames.di

import com.example.watchgames.data.engine.FlappyBirdEngine
import com.example.watchgames.data.sensor.GyroSensorController
import com.example.watchgames.domain.engine.GameEngine
import com.example.watchgames.domain.sensor.SensorController
import com.example.watchgames.presentation.game.FlappyBirdViewModel
import org.koin.android.ext.koin.androidContext
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val appModule = module {
    // Each ViewModel gets its own engine and sensor instance (factory scope)
    factory<GameEngine> { FlappyBirdEngine() }
    factory<SensorController> { GyroSensorController(androidContext()) }

    viewModel { FlappyBirdViewModel(get(), get()) }
}
