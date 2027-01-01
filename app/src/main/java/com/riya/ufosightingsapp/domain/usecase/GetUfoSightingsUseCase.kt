package com.riya.ufosightingsapp.domain.usecase

import com.riya.ufosightingsapp.domain.repository.UfoRepository

class GetUfoSightingsUseCase(private val repository: UfoRepository) {
    operator fun invoke() = repository.getSightings()
}
