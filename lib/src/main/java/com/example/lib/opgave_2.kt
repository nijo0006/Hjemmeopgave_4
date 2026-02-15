package com.example.lib

// Kilde til import af LocalDate: https://www.w3schools.com/java/java_date.asp
import java.time.LocalDate

//Det virkede ikke at lave dem private :(((
class RedditPost(
    var author: String,
    var title: String,
    //bestemmer værdien med det samme
    var upvotes: Int = 1,
    var downvotes: Int = 0
) {

    val date: LocalDate = LocalDate.now()

//laver en funktion hvor jeg bestemmer hvad der skal ske med propertien - den skal tælle op
    // kilde: https://medium.com/@cugo15/incrementing-operator-in-kotlin-a2208412e7ba
    //Må ikke hedde det samme som variablen fra classen - derfor upvote i stedet for upvotes igen
    fun upvote() {
        upvotes++

    }
}
fun main() {
    //fylder
    val post1 = RedditPost("Nina", "Kotlin er møøøøg svært omg")

    println(post1.title)
    println(post1.author)
    println(post1.date)

    post1.upvote()
    println(post1.upvotes)
}

//Kunne ikke finde ud af at gøre sådan, at de kan sorteres :(
