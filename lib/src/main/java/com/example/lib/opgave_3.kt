package com.example.lib

class RedditFrontPage(
    //En liste over alle posts
    var posts: MutableList<RedditPost> = mutableListOf()

){
    //funktion til sletning af post ud fra index
    // removeAt kilde: https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-mutable-list/remove-at.html
    // og https://stackoverflow.com/questions/66531029/how-to-remove-an-element-at-a-specified-location-from-a-list-in-kotlin
    fun deletePost(index: Int){
posts.removeAt(index)
    }
}
fun main() {
//bruger samme class fra før: RedditPost
    //opretter posts
    val post1 = RedditPost("Claus", "Kotlin er svært")
    val post2 = RedditPost("Bob", "Jeg elsker kaffe")

    // val til postsene, så vi kan bruge den i kaldet
    val redditFrontPageToDelete = RedditFrontPage()

    //tilføjer posts til den tomme liste
    redditFrontPageToDelete.posts.add(post1)
    redditFrontPageToDelete.posts.add(post2)

    //sletter postet på index 0
    redditFrontPageToDelete.deletePost(0)

    //det printer Bob, hvilket vil sige, at Claus er fjernet fra listen
    println(redditFrontPageToDelete.posts[0].author)
}


