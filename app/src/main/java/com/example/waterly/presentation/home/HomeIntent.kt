package com.example.waterly.presentation.home

sealed interface HomeIntent {
    data class AddWater(val amount: Int) : HomeIntent
}
