package com.riya.ufosightingsapp.domain.usecase

data class UfoUseCases(
    val getSightings: GetUfoSightingsUseCase,
    val addSighting: AddUfoSightingUseCase,
    val removeSighting: RemoveUfoSightingUseCase
)