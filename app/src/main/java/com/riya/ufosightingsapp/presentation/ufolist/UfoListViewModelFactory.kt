package com.riya.ufosightingsapp.presentation.ufolist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.riya.ufosightingsapp.domain.usecase.UfoUseCases

class UfoListViewModelFactory(private val useCases: UfoUseCases) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return UfoListViewModel(useCases) as T
    }
}