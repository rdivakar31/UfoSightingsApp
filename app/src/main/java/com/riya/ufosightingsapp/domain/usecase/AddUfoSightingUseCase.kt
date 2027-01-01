package com.riya.ufosightingsapp.domain.usecase

import com.riya.ufosightingsapp.domain.model.UfoSighting
import com.riya.ufosightingsapp.domain.repository.UfoRepository

class AddUfoSightingUseCase(private val repository: UfoRepository) {
    operator fun invoke(sighting: UfoSighting) {
        repository.addSighting(sighting)
    }
}