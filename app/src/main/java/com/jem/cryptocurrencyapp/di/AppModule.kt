package com.jem.cryptocurrencyapp.di

import com.jem.cryptocurrencyapp.common.Constants
import com.jem.cryptocurrencyapp.data.remote.dto.coinPaprikaApi
import com.jem.cryptocurrencyapp.data.repository.CoinRepositoryImpl
import com.jem.cryptocurrencyapp.domain.repository.CoinRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

//Make our dependancies replacaable
@Module
//Singletoncomponent it wil live as long as our app(the depenanciwes)
@InstallIn(SingletonComponent::class)
object AppModule {
    @Provides
    @Singleton
    fun providePaprikaApi(): coinPaprikaApi {
        return Retrofit.Builder()
            .baseUrl(Constants.BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(coinPaprikaApi::class.java)


    }
    @Provides
    @Singleton
    fun provideCoinRepository(api: coinPaprikaApi): CoinRepository{
        return CoinRepositoryImpl(api)
    }


}