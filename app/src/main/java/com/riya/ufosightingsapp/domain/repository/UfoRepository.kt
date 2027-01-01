package com.riya.ufosightingsapp.domain.repository

import com.riya.ufosightingsapp.domain.model.UfoSighting


interface UfoRepository {
    fun getSightings(): List<UfoSighting>
    fun addSighting(sighting: UfoSighting)
    fun removeSighting(sighting: UfoSighting)
}