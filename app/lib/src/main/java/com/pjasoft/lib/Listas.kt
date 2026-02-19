package com.pjasoft.lib

fun main(){
    val numeros = listOf(11,32,13,4,52,61,7,318,29,210)
    val numerosQueCambian = mutableListOf(1,12,321)
    numerosQueCambian.add(2)
    numerosQueCambian.add(3)
    var numeroMaximo = numeros[0]
    //println(unNumero)
    // Operador aritmetico
    for(n in numeros){
        if(n > numeroMaximo){
            numeroMaximo = n
        }
    }
    println(numeroMaximo)
    val palindromo = "anita lava la tina"
    for(letra in palindromo){
        println(letra)
    }
}