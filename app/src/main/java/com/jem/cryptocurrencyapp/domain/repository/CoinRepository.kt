package com.jem.cryptocurrencyapp.domain.repository

import com.jem.cryptocurrencyapp.data.remote.dto.CoinDetailDto
import com.jem.cryptocurrencyapp.data.remote.dto.CoinDto

interface CoinRepository {
    suspend fun getCoins(): List<CoinDto>
    suspend fun getCoinById(coinId: String): CoinDetailDto

}