package com.kaviriteshgupta.artiumacademyassignment.utils

import com.google.gson.Gson
import com.kaviriteshgupta.artiumacademyassignment.domain.model.Lesson
import java.net.URLDecoder
import java.net.URLEncoder
import java.nio.charset.StandardCharsets

fun String.decode(): String = URLDecoder.decode(
    this,
    StandardCharsets.UTF_8.toString()
)

fun Lesson.toNavArg(): String {
    val json = Gson().toJson(this)
    return URLEncoder.encode(json, StandardCharsets.UTF_8.toString())
}

fun Lesson.sampleLessonNotes() = """
$lessonTitle by $mentorName

1. Warm up your voice with breathing exercises.
2. Practice pitch control using simple scales.
3. Apply the technique to your favorite song.
4. Record and review your performance daily.
5. Warm up with slow scales before starting the piece.
6. Focus on keeping a steady tempo throughout the practice.
7. Use a metronome set to 60 bpm for accuracy.
8. Break the song into smaller sections to master difficult parts.
9. "Practice left-hand fingering separately before combining hands.
10. "Pay attention to dynamics — play soft passages with control.
11. "Record yourself to track progress and identify mistakes.
12. "Repeat tricky bars at least 5 times without error before moving on.
13. "Experiment with different picking techniques for smoother transitions.
14. "Work on vibrato and bending to add expression to the melody.
15. "Rest for 2 minutes after every 15 minutes of intense practice.
16. "Gradually increase tempo by 5 bpm after each clean run.
17. "Listen to a professional recording to match tone and style.
18. "Use lighter pressure on high notes to maintain clarity.
19. "End practice with a full playthrough at performance speed.

Tip: Consistency is key to improvement.
""".trimIndent()