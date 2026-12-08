package com.example.waterly.di

import androidx.room.Room
import com.example.waterly.data.local.WaterDatabase
import com.example.waterly.data.repository.SettingsRepositoryImpl
import com.example.waterly.data.repository.WaterRepositoryImpl
import com.example.waterly.domain.repository.SettingsRepository
import com.example.waterly.domain.repository.WaterRepository
import com.example.waterly.core.datastore.ThemePreferences
import com.example.waterly.core.datastore.WaterGoalPreferences
import com.example.waterly.presentation.home.HomeViewModel
import com.example.waterly.presentation.history.HistoryViewModel
import com.example.waterly.presentation.statistics.StatisticsViewModel
import com.example.waterly.presentation.settings.ThemeViewModel
import com.example.waterly.presentation.settings.WaterGoalViewModel
import com.example.waterly.presentation.settings.ResetWaterDataViewModel
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val appModule = module {

    single {
        Room.databaseBuilder(
            androidContext(),
            WaterDatabase::class.java,
            "waterly_database"
        ).build()
    }

    single {
        get<WaterDatabase>().waterEntryDao()
    }

    single<WaterRepository> {
        WaterRepositoryImpl(get())
    }

    single {
        ThemePreferences(androidContext())
    }

    single {
        WaterGoalPreferences(androidContext())
    }

    single<SettingsRepository> {
        SettingsRepositoryImpl(
            themePreferences = get(),
            waterGoalPreferences = get()
        )
    }

    viewModel {
        HomeViewModel(
            waterRepository = get(),
            settingsRepository = get()
        )
    }

    viewModel {
        HistoryViewModel(get())
    }

    viewModel {
        StatisticsViewModel(
            get(),
            get()
        )
    }

    viewModel {
        ThemeViewModel(get())
    }

    viewModel {
        WaterGoalViewModel(get())
    }

    viewModel {
        ResetWaterDataViewModel(get())
    }
}
