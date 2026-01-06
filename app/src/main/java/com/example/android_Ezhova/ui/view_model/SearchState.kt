package com.example.android_Ezhova.ui.view_model

import com.example.android_Ezhova.creator.Storage
import com.example.android_Ezhova.data.network.RetrofitNetworkClient
import com.example.android_Ezhova.domain.Track
import com.example.android_Ezhova.data.network.TracksRepositoryImpl
import com.example.android_Ezhova.domain.TracksRepository

sealed class SearchState {
    object Initial: SearchState() // Первоначальное cостояние экрана
    object Searching: SearchState() // Cостояние экрана при начале поиска
    data class Success(val list: List<Track>): SearchState() // Cостояние экрана при успешном завершении поиска
    data class Fail(val error: String): SearchState() // Cостояние экрана, если при запросе к серверу произошла ошибка
}

object Creator {
    // Создаём и возвращаем репозиторий для работы с треками
    fun getTracksRepository(): TracksRepository {
        return TracksRepositoryImpl(RetrofitNetworkClient(Storage()))
    }
}