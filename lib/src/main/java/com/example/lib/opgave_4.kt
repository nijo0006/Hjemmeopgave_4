package com.example.lib
//Kilde: https://www.baeldung.com/kotlin/frequency-map
// Tog basically deres og ændrede til String i stedet for Int
fun main(){

    val words = listOf("apple", "banana", "apple", "orange", "banana", "apple", "orange", "banana", "apple","banana", "apple", "orange", "banana","banana", "apple", "orange", "apple", "orange", "banana")

    //laver funktion med
    fun frequencyMap(list: List<String>): MutableMap<String, Int> {
        val map = mutableMapOf<String, Int>()
        for (value in list) {
            val count = map.getOrDefault(value, 0)
            map[value] = count + 1
        }
        return map
    }
    //jeg kaver en variabel til at gemme resultatet og listen vi lige har lavet
    val frequency = frequencyMap(words)

    println(frequency)
}


//Jeg nåede desværre ikke resten af opgaverne :(
