package com.riya.ufosightingsapp

import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.ViewModelProvider
import com.riya.ufosightingsapp.domain.repository.InMemoryUfoRepository
import com.riya.ufosightingsapp.domain.usecase.AddUfoSightingUseCase
import com.riya.ufosightingsapp.domain.usecase.GetUfoSightingsUseCase
import com.riya.ufosightingsapp.domain.usecase.RemoveUfoSightingUseCase
import com.riya.ufosightingsapp.domain.usecase.UfoUseCases
import com.riya.ufosightingsapp.presentation.screens.UfoListScreen
import com.riya.ufosightingsapp.presentation.ufolist.UfoListViewModel
import com.riya.ufosightingsapp.presentation.ufolist.UfoListViewModelFactory
import com.riya.ufosightingsapp.presentation.ui.theme.UfoSightingsAppTheme

class MainActivity : ComponentActivity() {
    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // STEP 1: Create repository
        val repository = InMemoryUfoRepository()

        // STEP 2: Bundle use cases
        val useCases = UfoUseCases(
            getSightings = GetUfoSightingsUseCase(repository),
            addSighting = AddUfoSightingUseCase(repository),
            removeSighting = RemoveUfoSightingUseCase(repository)
        )

        // STEP 3: Create ViewModel with factory
        val viewModelFactory = UfoListViewModelFactory(useCases)
        val viewModel = ViewModelProvider(this, viewModelFactory)[UfoListViewModel::class.java]

        // STEP 4: Set Compose content
        setContent {
            UfoSightingsAppTheme {
                UfoListScreen(viewModel)
            }
        }
    }
}