package com.riya.ufosightingsapp.presentation.ufolist

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.riya.ufosightingsapp.domain.model.SightingType
import com.riya.ufosightingsapp.domain.model.UfoSighting
import com.riya.ufosightingsapp.domain.usecase.UfoUseCases
import java.time.LocalDateTime
import kotlin.random.Random

class UfoListViewModel(private val useCases: UfoUseCases) : ViewModel() {

    private val _sightings = mutableStateListOf<UfoSighting>()
    val sightings: List<UfoSighting> get() = _sightings

    init {
        loadSightings()
    }

    private fun loadSightings() {
        _sightings.clear()
        _sightings.addAll(useCases.getSightings())
    }

    @RequiresApi(Build.VERSION_CODES.O)
    fun addRandomSighting() {
        val newSighting = UfoSighting(
            dateTime = LocalDateTime.now(),
            type = if (Random.nextBoolean()) SightingType.Blob else SightingType.LampShade,
            speedKnots = Random.nextInt(1, 20)
        )
        useCases.addSighting(newSighting)
        loadSightings()
    }

    fun removeSighting(sighting: UfoSighting) {
        useCases.removeSighting(sighting)
        loadSightings()
    }
}