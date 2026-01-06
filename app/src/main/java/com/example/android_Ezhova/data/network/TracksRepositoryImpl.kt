package com.example.android_Ezhova.data.network

import com.example.android_Ezhova.data.dto.TracksSearchRequest
import com.example.android_Ezhova.data.dto.TracksSearchResponse
import com.example.android_Ezhova.domain.NetworkClient
import com.example.android_Ezhova.domain.Track
import com.example.android_Ezhova.domain.TracksRepository
import kotlinx.coroutines.delay

// Это всё с 5 спринта, тут мы просто симулируем API как будто у нас есть
class TracksRepositoryImpl(private val networkClient: NetworkClient) : TracksRepository {

    override suspend fun searchTracks(expression: String): List<Track> {
        val response = networkClient.doRequest(TracksSearchRequest(expression))
        delay(1000)
        return if (response.resultCode == 200) {
            (response as TracksSearchResponse).results.map {
                val seconds = it.trackTimeMillis / 1000
                val minutes = seconds / 60
                val trackTime = "%02d".format(minutes) + ":" + "%02d".format(seconds - minutes * 60)
                Track(it.trackName, it.artistName, trackTime)
            }
        } else {
            emptyList()
        }
    }
}