package com.example.android_Ezhova.domain

import com.example.android_Ezhova.data.dto.BaseResponse

interface NetworkClient {
    fun doRequest(dto: Any): BaseResponse
}