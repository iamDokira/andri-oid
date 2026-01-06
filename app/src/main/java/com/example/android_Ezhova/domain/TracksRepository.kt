package com.example.android_Ezhova.domain

interface TracksRepository {
    suspend fun searchTracks(expression: String): List<Track>
}