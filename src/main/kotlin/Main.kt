package org.example

import kotlin.system.*
import kotlinx.coroutines.*


import kotlinx.coroutines.*

fun main() {
    runBlocking {
        launch {
            withContext(Dispatchers.Default) {
                delay(1000)
                println("10 results found.")
            }
        }
        println("Loading...")
    }
}




/*
fun main() {
    val time = measureTimeMillis {
        runBlocking {
            println("Weather forecast")
            println(getWeatherReport())
        }
    }
    println("Execution Time ${time / 1000.0} secons")
}

suspend fun getForecast(): String{
    delay(1000)
    return "Sunny"
}

suspend fun getTemperature(): String {
    delay(1000)
    // throw AssertionError("Unvalid")
    return "30\u00b0C"
}

suspend fun getWeatherReport() = coroutineScope {
    val forecast = async { getForecast() }
    val temperature = async { getTemperature() }

    delay(200)
    temperature.cancel()

    "${forecast.await()}"
}

 Try Catch in async()
suspend fun getWeatherReport() = coroutineScope{
    val forecast:Deferred<String> = async {
        getForecast()
    }
    val temperature:Deferred<String> = async {
        try {
            getTemperature()
        } catch (e: AssertionError) {
            println("caught exception $e")
            "{ no temperature found }"
        }
    }
    "${forecast.await()} ${temperature.await()}"
}
 */

