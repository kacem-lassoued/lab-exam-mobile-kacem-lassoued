package com.example.projetmobilekacemlassoued.data

data class Question(
    val id: Int,
    val imageResName: String, 
    val questionText: String,
    val options: List<String>,
    val correctAnswerIndex: Int
)

data class Category(
    val id: Int,
    val name: String,
    val description: String
)

enum class Difficulty(val seconds: Int, val points: Int) {
    EASY(20, 10),
    MEDIUM(15, 20),
    HARD(10, 30)
}

object QuizData {
    val categories = listOf(
        Category(1, "Tunisia vs The World", "Can you identify which monuments are in Tunisia?")
    )

    private const val NOT_TUNISIA = "Not in Tunisia"

    val romanQuestions = listOf(
        Question(
            1, "amphitheatre_of_el8jem", 
            "Where is this majestic Roman amphitheatre located?",
            listOf("Sousse", "El Jem", "Rome", NOT_TUNISIA),
            1
        ),
        Question(
            2, "coliseum", 
            "Look at this famous amphitheatre. Where is it?",
            listOf("El Jem", "Carthage", "Sousse", NOT_TUNISIA),
            3
        ),
        Question(
            3, "dougga_theater", 
            "This well-preserved Roman theater is found in:",
            listOf("Dougga", "Sbeitla", "Uthina", NOT_TUNISIA),
            0
        ),
        Question(
            4, "france", 
            "Is this Roman archaeological site located in Tunisia?",
            listOf("Yes, in Dougga", "Yes, in Utique", "Yes, in Sbeitla", NOT_TUNISIA),
            3
        ),
        Question(
            5, "sbeitla_temple", 
            "These three temples are the heart of which ancient city?",
            listOf("Dougga", "Sbeitla", "Uthina", NOT_TUNISIA),
            1
        ),
        Question(
            6, "libya", 
            "Is this impressive Roman site part of the Tunisian heritage?",
            listOf("Yes, near Tataouine", "Yes, in Gafsa", "Tunis", NOT_TUNISIA),
            3
        ),
        Question(
            7, "hneya_zaghouene",
            "These famous Roman aqueducts bring water from:",
            listOf("Zaghouan", "Kairouan", "Siliana", NOT_TUNISIA),
            0
        ),
        Question(
            8, "croatia", 
            "Does this monument belong to Tunisia?",
            listOf("Yes, in Bizerte", "Yes, in Tabarka", "Yes, in Mahdia", NOT_TUNISIA),
            3
        ),
        Question(
            9, "maktar", 
            "The archaeological ruins of Maktar are situated in:",
            listOf("Siliana", "Kef", "Kasserine", NOT_TUNISIA),
            0
        ),
        Question(
            10, "bella_regia_villa", 
            "Bullaregia is famous for its underground villas. It is in:",
            listOf("Jendouba", "Beja", "Tunis", NOT_TUNISIA),
            0
        )
    )
}
