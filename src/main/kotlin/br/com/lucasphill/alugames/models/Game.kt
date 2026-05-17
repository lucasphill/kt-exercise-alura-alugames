package br.com.lucasphill.alugames.models

data class Game(var title: String, var image: String,) {
    var description: String? = null

    override fun toString(): String {
        return "title='$title' \nimage='$image' \ndescription=${if(description != null) "'$description'" else ""}"
    }
}