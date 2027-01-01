package com.riya.ufosightingsapp.domain.usecase

import com.riya.ufosightingsapp.domain.model.UfoSighting
import com.riya.ufosightingsapp.domain.repository.UfoRepository

class RemoveUfoSightingUseCase(private val repository: UfoRepository) {
    operator fun invoke(sighting: UfoSighting) {
        repository.removeSighting(sighting)
    }
}