package com.example.waterly.di

import androidx.room.Room
import com.example.waterly.data.local.WaterDatabase
import com.example.waterly.data.repository.WaterRepositoryImpl
import com.example.waterly.domain.repository.WaterRepository
import com.example.waterly.presentation.home.HomeViewModel
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module
import com.example.waterly.presentation.history.HistoryViewModel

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

    viewModel {
        HomeViewModel(get())
    }

    viewModel {
        HistoryViewModel(get())
    }
}