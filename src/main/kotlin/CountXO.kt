package org.example

fun countXO(str: String): Boolean {
    val strlower = str.lowercase()

    var i = 0
    var countX = 0
    var countO = 0
    while (i < strlower.length) {
        if (strlower[i] == 'x') {
            countX++
        } else if (strlower[i] == 'o') {
            countO++
        }
        i++
    }

    return countO == countX && countO != 0

}

fun main() {
    println( countXO("xxoo"))
    println(countXO("xxxo"))
}