package com.estudos.bitcoinprice
import retrofit2.http.GET
import retrofit2.http.Query

interface BitcoinApi {
    @GET("simple/price")
    suspend fun getBitcoinPrice(
        @Query("ids") ids: String = "bitcoin",
        @Query("vs_currencies") vsCurrencies: String = "usd,brl"
    ): BitcoinPrice
}