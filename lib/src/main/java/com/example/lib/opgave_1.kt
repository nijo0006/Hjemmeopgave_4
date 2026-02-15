package com.example.lib

// Jeg laver først classen
class Article(
    val author: String,
    val title: String,
){
    //laver function til at override, som jeg bruger senere når jeg skal sætte artiklerne ind
    override fun toString(): String {
        return "Article: '$author', '$title'"
    }
}

fun addArticleToList(){
    var article1 = Article("Kurt Lin", "Null Pointer og de 7 Undtagelser")
    var article2 = Article("Anna Key-Value", "Map over Mit Kaotiske Liv")
    var article3 = Article("Bo L. Lean", "While(true): En Uendelig KaffePause")
    var article4 = Article("Ida Teration", "Loopet der Gik For Langt")
    var article5 = Article("Per Mission", "Hvordan Jeg Mistede Mine Semikoloner (og Fandt Kotlin")

    //opretter en tom liste
    val articleList: MutableList<String> = mutableListOf()

    // tilføjer artiklerne én ad gangen
    articleList.add(article1.toString())
    articleList.add(article2.toString())
    articleList.add(article3.toString())
    articleList.add(article4.toString())
    articleList.add(article5.toString())

    println(articleList)
}

//kalder min function inde i main
fun main() {
    addArticleToList()
}