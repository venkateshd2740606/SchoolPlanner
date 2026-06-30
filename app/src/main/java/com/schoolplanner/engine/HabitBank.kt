package com.schoolplanner.engine

import com.schoolplanner.domain.model.HabitCategory
import com.schoolplanner.domain.model.HabitLesson

object HabitBank {

    val all: List<HabitLesson> = listOf(
        lesson(
            id = 1,
            title = "Brush Teeth",
            category = HabitCategory.HABIT,
            emoji = "🪥",
            stickerReward = "⭐",
            storyLines = listOf(
                "Every morning and night, Sam the squirrel brushes his teeth.",
                "He uses a pea-sized amount of toothpaste on his brush.",
                "Sam brushes in small circles for two minutes.",
                "He spits, rinses, and smiles in the mirror!",
                "Clean teeth keep Sam healthy and happy."
            ),
            quizQuestion = "When should you brush your teeth?",
            options = listOf("Morning and night", "Only on Sundays", "Never", "Only when they hurt"),
            correctIndex = 0
        ),
        lesson(
            id = 2,
            title = "Wash Hands",
            category = HabitCategory.HABIT,
            emoji = "🧼",
            stickerReward = "💧",
            storyLines = listOf(
                "Mia the monkey loves to play outside.",
                "Before eating, she washes her hands with soap.",
                "She scrubs for 20 seconds — sing a happy song!",
                "Rinse with clean water and dry with a towel.",
                "Clean hands keep germs away."
            ),
            quizQuestion = "When should you wash your hands?",
            options = listOf("Before eating", "After playing in mud only", "Never", "Only at school"),
            correctIndex = 0
        ),
        lesson(
            id = 3,
            title = "Eat Healthy",
            category = HabitCategory.HABIT,
            emoji = "🥗",
            stickerReward = "🍎",
            storyLines = listOf(
                "Ben the bear eats colorful fruits and vegetables.",
                "He tries new foods and drinks plenty of water.",
                "Too many sweets can hurt his tummy.",
                "Healthy food gives Ben energy to play and learn.",
                "A balanced plate makes Ben strong!"
            ),
            quizQuestion = "Which food helps you grow strong?",
            options = listOf("Fruits and vegetables", "Only candy", "Only chips", "Nothing"),
            correctIndex = 0
        ),
        lesson(
            id = 4,
            title = "Sleep On Time",
            category = HabitCategory.HABIT,
            emoji = "🌙",
            stickerReward = "😴",
            storyLines = listOf(
                "Lily the lamb goes to bed at the same time each night.",
                "She reads a calm story and turns off screens early.",
                "A cozy blanket helps Lily feel safe.",
                "Good sleep helps her brain and body grow.",
                "Rested Lily wakes up ready for a new day!"
            ),
            quizQuestion = "Why is sleep important?",
            options = listOf("It helps your body grow", "It is boring", "Only adults need sleep", "Sleep is bad"),
            correctIndex = 0
        ),
        lesson(
            id = 5,
            title = "Tidy Toys",
            category = HabitCategory.HABIT,
            emoji = "🧸",
            stickerReward = "📦",
            storyLines = listOf(
                "Ollie the otter loves his toys.",
                "When playtime ends, Ollie puts toys in their boxes.",
                "He checks the floor so no one trips.",
                "A tidy room is safe and easy to find things.",
                "Ollie feels proud when his room is neat!"
            ),
            quizQuestion = "What should you do after playing?",
            options = listOf("Put toys away", "Leave them on the floor", "Hide them", "Throw them"),
            correctIndex = 0
        ),
        lesson(
            id = 6,
            title = "Say Please & Thank You",
            category = HabitCategory.HABIT,
            emoji = "💬",
            stickerReward = "🤝",
            storyLines = listOf(
                "Ria the rabbit asks kindly: \"Please, may I have some water?\"",
                "When someone helps her, Ria says \"Thank you!\"",
                "Kind words make friends smile.",
                "Please and thank you show respect.",
                "Ria's manners make everyone happy."
            ),
            quizQuestion = "What do you say when someone helps you?",
            options = listOf("Thank you", "Go away", "Nothing", "Give me more"),
            correctIndex = 0
        ),
        lesson(
            id = 7,
            title = "Stranger Danger",
            category = HabitCategory.SAFETY,
            emoji = "🚫",
            stickerReward = "🛡️",
            storyLines = listOf(
                "Kavi knows some people are strangers.",
                "Strangers may look friendly, but Kavi does not go with them.",
                "If a stranger offers candy or a ride, Kavi says NO.",
                "Kavi runs to a trusted adult — parent, teacher, or guard.",
                "Staying with people you know keeps you safe."
            ),
            quizQuestion = "What should you do if a stranger asks you to come?",
            options = listOf("Say no and tell a trusted adult", "Go with them", "Take candy", "Hide forever"),
            correctIndex = 0
        ),
        lesson(
            id = 8,
            title = "Road Safety",
            category = HabitCategory.SAFETY,
            emoji = "🚦",
            stickerReward = "🛑",
            storyLines = listOf(
                "Priya always holds a grown-up's hand near roads.",
                "She stops at the red light and looks both ways.",
                "She uses zebra crossings and never runs on the road.",
                "Helmets protect her head when riding a cycle.",
                "Road rules keep Priya safe every day."
            ),
            quizQuestion = "What color light means STOP?",
            options = listOf("Red", "Green", "Blue", "Yellow means go"),
            correctIndex = 0
        ),
        lesson(
            id = 9,
            title = "Fire Safety",
            category = HabitCategory.SAFETY,
            emoji = "🔥",
            stickerReward = "🧯",
            storyLines = listOf(
                "Never play with matches or lighters.",
                "If you see fire, tell an adult right away.",
                "If smoke fills a room, crawl low and go outside.",
                "Know your family's meeting spot outside the home.",
                "Fire drills help everyone stay calm and safe."
            ),
            quizQuestion = "What should you do if you see fire?",
            options = listOf("Tell an adult immediately", "Hide under the bed", "Play with it", "Ignore it"),
            correctIndex = 0
        ),
        lesson(
            id = 10,
            title = "Emergency 112 / 108",
            category = HabitCategory.SAFETY,
            emoji = "📞",
            stickerReward = "🆘",
            storyLines = listOf(
                "In India, 112 is the emergency number for help.",
                "108 is for ambulance and medical emergencies.",
                "Only call when there is a real emergency.",
                "Tell the operator your name and what happened.",
                "Stay on the line until help arrives."
            ),
            quizQuestion = "Which number do you call for an ambulance in India?",
            options = listOf("108", "99999", "123", "0"),
            correctIndex = 0
        ),
        lesson(
            id = 11,
            title = "Don't Touch Socket",
            category = HabitCategory.SAFETY,
            emoji = "⚡",
            stickerReward = "🔌",
            storyLines = listOf(
                "Electrical sockets can give a dangerous shock.",
                "Never put fingers or objects into a socket.",
                "Do not touch wires or plugs with wet hands.",
                "Ask a grown-up to plug in devices for you.",
                "Staying away from sockets keeps you safe."
            ),
            quizQuestion = "Should you touch an electrical socket?",
            options = listOf("No, never", "Yes, always", "Only with wet hands", "Only when alone"),
            correctIndex = 0
        ),
        lesson(
            id = 12,
            title = "Safe at Home",
            category = HabitCategory.SAFETY,
            emoji = "🏠",
            stickerReward = "🏡",
            storyLines = listOf(
                "Lock the door when an adult is not home — only with permission.",
                "Do not open the door for strangers.",
                "Keep sharp objects and medicines away from reach.",
                "Tell a grown-up if something feels unsafe.",
                "Your home is safe when you follow these rules."
            ),
            quizQuestion = "Should you open the door for a stranger?",
            options = listOf("No", "Yes, always", "Only if they bring gifts", "Only at night"),
            correctIndex = 0
        )
    )

    fun byId(id: Int): HabitLesson = all.first { it.id == id }

    fun byIndex(index: Int): HabitLesson = all[index.coerceIn(0, all.lastIndex)]

    private fun lesson(
        id: Int,
        title: String,
        category: HabitCategory,
        emoji: String,
        stickerReward: String,
        storyLines: List<String>,
        quizQuestion: String,
        options: List<String>,
        correctIndex: Int
    ): HabitLesson = HabitLesson(
        id = id,
        title = title,
        category = category,
        storyLines = storyLines,
        emoji = emoji,
        quizQuestion = quizQuestion,
        quizOptions = options,
        quizCorrectIndex = correctIndex,
        stickerReward = stickerReward
    )
}
