package br.com.lucasphill.alugames.services

import br.com.lucasphill.alugames.models.InfoGame
import com.google.gson.Gson
import java.net.URI
import java.net.http.HttpClient
import java.net.http.HttpRequest
import java.net.http.HttpResponse

class ApiService {
    fun searchGame(gameId: String): InfoGame? {
        val client: HttpClient = HttpClient.newHttpClient()
        val request = HttpRequest
            .newBuilder()
            .uri(URI.create("https://www.cheapshark.com/api/1.0/games?id=$gameId"))
            .build()
        val response = client
            .send(request, HttpResponse.BodyHandlers.ofString())
        val json = response.body()

        val gson = Gson()
        return gson.fromJson(json, InfoGame::class.java)
    }
}