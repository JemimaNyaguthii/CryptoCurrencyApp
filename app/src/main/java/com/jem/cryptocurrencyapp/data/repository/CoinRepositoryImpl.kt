package com.jem.cryptocurrencyapp.data.repository

import com.jem.cryptocurrencyapp.data.remote.dto.CoinDetailDto
import com.jem.cryptocurrencyapp.data.remote.dto.CoinDto
import com.jem.cryptocurrencyapp.data.remote.dto.coinPaprikaApi
import com.jem.cryptocurrencyapp.domain.repository.CoinRepository
import javax.inject.Inject

class CoinRepositoryImpl @Inject constructor(
    private val api: coinPaprikaApi
) : CoinRepository {
    override suspend fun getCoins(): List<CoinDto> {
        return api.getCoins()
    }

    override suspend fun getCoinById(coinId: String): CoinDetailDto {
        return api.getCoinById(coinId)
    }
}