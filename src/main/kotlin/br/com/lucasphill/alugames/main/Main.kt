package br.com.lucasphill.alugames.main

import br.com.lucasphill.alugames.models.Game
import br.com.lucasphill.alugames.services.ApiService
import java.util.*

fun main() {
    val reader = Scanner(System.`in`)
    print("Enter game ID: ")
    var gameId = reader.nextLine()

    var api = ApiService()
    var myGame: Game? = null

    val result = runCatching {
        val myInfoGame = api.searchGame(gameId) ?: throw NullPointerException()
        myGame = Game(myInfoGame.info.title, myInfoGame.info.thumb)
        println(myGame)
    }

    result.onFailure { println("Jogo inexistente. Tente outro ID") }
    result.onSuccess {
        println("Deseja inserir uma descrição? (Y/N)")
        val option = reader.nextLine()
        if(option.equals("Y", true)){
            println("Insira a descrição")
            val userDescription = reader.nextLine()
            myGame?.description = userDescription
        } else {
            myGame?.description = myGame.title
        }
        println(myGame)
    }

    println("Busca finalizada.")
}