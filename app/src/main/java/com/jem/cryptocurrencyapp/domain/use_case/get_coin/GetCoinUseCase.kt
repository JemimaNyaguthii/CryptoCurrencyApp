package com.jem.cryptocurrencyapp.domain.use_case.get_coin

import com.jem.cryptocurrencyapp.common.Resource
import com.jem.cryptocurrencyapp.data.remote.dto.toCoin
import com.jem.cryptocurrencyapp.data.remote.dto.toCoinDetail
import com.jem.cryptocurrencyapp.domain.model.Coin
import com.jem.cryptocurrencyapp.domain.model.CoinDetail
import com.jem.cryptocurrencyapp.domain.repository.CoinRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject

 //A use case should omly have one public function which is used to execute the use case which is the getting the coins dedyails
//Its purpose is to retrieve a list of cryptocurrency coins from a repository and emit the results as a Flow of Resource states
//(Loading, Success, or Error). It uses dependency injection and handles network-related errors gracefully.
    class GetCoinUseCase @Inject constructor(
//    inject the interface since its easily replaceable and it is testable
        private val repository: CoinRepository
    ) {
        //    operator fun invoke(): The operator keyword allows the class to be called like a function
//    (e.g., getCoinsUseCase() instead of getCoinsUseCase.invoke()). This is a common Kotlin idiom for use cases.
        operator  fun invoke():Flow<Resource<CoinDetail>> = flow {
            try {
                emit(Resource.Loading())
//    toCoin: An extension function to convert a DTO (Data Transfer Object) from the data layer to a domain model Coin.
                val coin = repository.getCoinById(coinId).toCoinDetail()
                emit(Resource.Success(coin))

            }catch (e: HttpException){
                emit(Resource.Error(e.localizedMessage ?:"An unexpected error occurred"))

            }catch (e: IOException){
                emit(Resource.Error("Coulnt Reach server .Check your Internet Connection"))
            }
        }
    }
