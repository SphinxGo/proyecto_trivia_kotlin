package com.example.app_kotlin.trivia

data class Question(
    val text: String,
    val options: List<String>,
    val correctIndex: Int
)

fun seedQuestions(): List<Question> {
    return listOf(
        Question("Capital de Chile?", listOf("Santiago","Lima","Buenos Aires","Bogotá"),0),
        Question("2 + 2 ?", listOf("3","4","5","6"),1),
        Question("Color del cielo?", listOf("Rojo","Azul","Verde","Amarillo"),1),
        Question("Planeta rojo?", listOf("Marte","Venus","Jupiter","Mercurio"),0),
        Question("Animal que ladra?", listOf("Perro","Gato","Caballo","Pájaro"),0),
        Question("Lenguaje Android?", listOf("Kotlin","Python","C++","Ruby"),0),
        Question("5 x 5 ?", listOf("20","25","30","10"),1),
        Question("Océano más grande?", listOf("Atlántico","Índico","Pacífico","Ártico"),2),
        Question("Metal precioso?", listOf("Hierro","Oro","Plata","Cobre"),1),
        Question("Capital de Francia?", listOf("Roma","Madrid","París","Lisboa"),2),
        Question("Animal más grande?", listOf("Elefante","Ballena azul","Tigre","Caballo"),1),
        Question("Lenguaje web?", listOf("HTML","Java","Swift","Kotlin"),0),
        Question("3 x 3 ?", listOf("6","9","12","3"),1),
        Question("Gas que respiramos?", listOf("Oxígeno","Hidrógeno","Helio","Nitrógeno"),0),
        Question("Capital de Japón?", listOf("Seúl","Tokio","Pekín","Bangkok"),1)
    )
}