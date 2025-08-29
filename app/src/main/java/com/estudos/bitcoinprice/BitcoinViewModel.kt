package com.estudos.bitcoinprice

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlin.time.Duration.Companion.seconds

class BitcoinViewModel : ViewModel() {
    private val _bitcoinPrice = MutableStateFlow<Map<String, Double>?>(null)
    val bitcoinPrice: StateFlow<Map<String, Double>?> = _bitcoinPrice

    fun fetchBitcoinPrice() {
        viewModelScope.launch {
            while (true) {
                try {
                    val response = RetrofitInstance.api.getBitcoinPrice()
                    Log.d("BitcoinVM", "Resposta da API: $response")
                    _bitcoinPrice.value = response.bitcoin
                } catch (e: Exception) {
                    Log.e("BitcoinVM", "Erro ao buscar preço do bitcoin: ${e.message}", e)
                    _bitcoinPrice.value = null
                }
                delay(10.seconds)
            }
        }
    }
}