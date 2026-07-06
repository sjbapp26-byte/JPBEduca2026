package com.example.jpbeduca2026.Modelo

data class Word(val word: String, val level: Int)
data class FlashCard(val spanish: String, val english: String)
data class Story(val text: String, val blanks: List<String>, val options: List<String>, val tense: String)

object WordRepository {
    val pronunciationWords = listOf(
        Word("World", 1), Word("Through", 1), Word("Thought", 1), Word("Squirrel", 2),
        Word("Rural", 2), Word("Literature", 2), Word("Schedule", 2), Word("Colonel", 3),
        Word("Sixth", 3), Word("Everything", 1), Word("Height", 2), Word("Island", 1),
        Word("Knife", 1), Word("Muscle", 2), Word("Queue", 3), Word("Recipe", 2),
        Word("Sword", 1), Word("Wednesday", 1), Word("Yacht", 3), Word("Architecture", 3),
        Word("Boutique", 3), Word("Chaos", 2), Word("Determine", 2), Word("Enthusiasm", 3),
        Word("February", 2), Word("Guitar", 1), Word("Hierarchy", 3), Word("Iron", 1),
        Word("Jewelry", 3), Word("Knowledge", 2), Word("Library", 1), Word("Mischievous", 3),
        Word("Neighbor", 2), Word("Often", 1), Word("Psychology", 3), Word("Quinoa", 3),
        Word("Rhythm", 3), Word("Scissors", 2), Word("Tongue", 3), Word("Vulnerable", 3)
    )

    val flashCards = listOf(
        FlashCard("Comer", "Eat"), FlashCard("Beber", "Drink"), FlashCard("Correr", "Run"),
        FlashCard("Hablar", "Speak"), FlashCard("Dormir", "Sleep"), FlashCard("Escribir", "Write"),
        FlashCard("Leer", "Read"), FlashCard("Cantar", "Sing"), FlashCard("Bailar", "Dance"),
        FlashCard("Trabajar", "Work"), FlashCard("Estudiar", "Study"), FlashCard("Jugar", "Play")
    )

    val detectiveWords = listOf(
        "APPLE", "BEACH", "CHAIR", "DREAM", "EARTH", "FLAME", "GRAPE", "HOUSE", "IMAGE", "JUICE",
        "KNIFE", "LEMON", "MUSIC", "NIGHT", "OCEAN", "PIANO", "QUEEN", "RIVER", "SNAKE", "TABLE"
    )

    val stories = listOf(
        Story(
            "Yesterday, I _ to the park. I _ a beautiful bird.",
            listOf("went", "saw"),
            listOf("go", "went", "see", "saw", "gone", "seen"),
            "Past Simple"
        ),
        Story(
            "Every morning, she _ coffee. She _ reading books.",
            listOf("drinks", "loves"),
            listOf("drink", "drinks", "love", "loves", "drinking", "loved"),
            "Present Simple"
        )
    )
}
