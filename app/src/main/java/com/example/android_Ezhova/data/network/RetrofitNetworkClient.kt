package com.example.android_Ezhova.data.network

import com.example.android_Ezhova.creator.Storage
import com.example.android_Ezhova.data.dto.TracksSearchRequest
import com.example.android_Ezhova.data.dto.TracksSearchResponse
import com.example.android_Ezhova.domain.NetworkClient

// Это всё с 5 спринта, тут мы просто симулируем API как будто у нас есть

class RetrofitNetworkClient(private val storage: Storage) : NetworkClient {

    override fun doRequest(request: Any): TracksSearchResponse {
        val searchList = storage.search((request as TracksSearchRequest).expression)
        return TracksSearchResponse(searchList).apply { resultCode = 200 }
    }
}