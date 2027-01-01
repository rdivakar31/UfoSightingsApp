package com.riya.ufosightingsapp.domain.repository

import com.riya.ufosightingsapp.domain.model.UfoSighting

class InMemoryUfoRepository : UfoRepository {
    private val sightings = mutableListOf<UfoSighting>()

    override fun getSightings(): List<UfoSighting> = sightings.toList()

    override fun addSighting(sighting: UfoSighting) {
        sightings.add(sighting)
    }

    override fun removeSighting(sighting: UfoSighting) {
        sightings.removeIf { it.id == sighting.id }
    }
}