package com.estudos.bitcoinprice

import android.R.attr.text
import android.util.Log
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.seconds

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BitcoinScreen(
    modifier: Modifier = Modifier,
    viewModel: BitcoinViewModel = viewModel()
) {

    val bitcoinPrice by viewModel.bitcoinPrice.collectAsState()

    LaunchedEffect(Unit) {
        Log.d("BitcoinVM", "Chamando fetchBitcoinPrice")
        viewModel.fetchBitcoinPrice()
    }
    Log.d("BitcoinVM", "bitcoinPrice=$bitcoinPrice")
    Scaffold()
    { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            when {
                bitcoinPrice == null -> {
                    Text(
                        "Erro ao buscar preço.",
                        style = TextStyle(
                            color = Color.Red,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold
                        )
                    )
                }

                else -> {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Column(
                            verticalArrangement = Arrangement.spacedBy(4.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        )
                        {
                            bitcoinPrice?.get("brl")?.let { priceBRL ->
                                var highlight by remember(priceBRL) { mutableStateOf(false) }
                                val animatedColor by animateColorAsState(
                                    targetValue = if (highlight) Color(0xFF4CAF50) else Color.Black,
                                    animationSpec = tween(durationMillis = 500)
                                )
                                LaunchedEffect(priceBRL) {
                                    highlight = true
                                    delay(0.5.seconds)
                                    highlight = false
                                }
                                Text(
                                    text = "BRL",
                                    style = TextStyle(
                                        fontSize = 48.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Color(0xFF4CAF50)
                                    )
                                )
                                Text(
                                    text = "R$ $priceBRL",
                                    modifier = modifier.animateContentSize(),
                                    color = animatedColor,
                                    style = TextStyle(
                                        fontSize = 36.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                )
                            }
                        }

                        Column(
                            verticalArrangement = Arrangement.spacedBy(4.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        )
                        {
                            bitcoinPrice?.get("usd")?.let { priceUSD ->
                                var highlight by remember(priceUSD) { mutableStateOf(false) }
                                val animatedColor by animateColorAsState(
                                    targetValue = if (highlight) Color(0xFF2196F3) else Color.Black,
                                    animationSpec = tween(durationMillis = 500)
                                )
                                LaunchedEffect(priceUSD) {
                                    highlight = true
                                    delay(0.5.seconds)
                                    highlight = false
                                }
                                Text(
                                    text = "USD",
                                    style = TextStyle(
                                        fontSize = 48.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Color(0xFF2196F3)
                                    )
                                )
                                AnimatedContent(targetState = priceUSD) { value ->
                                    Text(
                                        text = "$$value",
                                        modifier = modifier.animateContentSize(),
                                        color = animatedColor,
                                        style = TextStyle(
                                            fontSize = 36.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
