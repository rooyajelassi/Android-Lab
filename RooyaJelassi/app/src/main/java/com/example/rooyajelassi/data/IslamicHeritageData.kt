package com.example.rooyajelassi.data

import com.example.rooyajelassi.R

object IslamicHeritageData {
    val questions = listOf(
        MonumentQuestion(
            id = 1,
            questionText = R.string.q1_text,
            imageRes = R.drawable.kairouan_mosque,
            options = listOf(R.string.q1_op1, R.string.q1_op2, R.string.q1_op3, R.string.q1_op4),
            correctAnswerIndex = 0,
            difficulty = Difficulty.EASY,
            keyFact = R.string.q1_fact
        ),
        MonumentQuestion(
            id = 2,
            questionText = R.string.q2_text,
            imageRes = R.drawable.zitouna_mosque,
            options = listOf(R.string.q2_op1, R.string.q2_op2, R.string.q2_op3, R.string.q2_op4),
            correctAnswerIndex = 1,
            difficulty = Difficulty.EASY,
            keyFact = R.string.q2_fact
        ),
        MonumentQuestion(
            id = 3,
            questionText = R.string.q3_text,
            imageRes = R.drawable.sidi_mahrez_mosque,
            options = listOf(R.string.q3_op1, R.string.q3_op2, R.string.q3_op3, R.string.q3_op4),
            correctAnswerIndex = 2,
            difficulty = Difficulty.MEDIUM,
            keyFact = R.string.q3_fact
        ),
        MonumentQuestion(
            id = 4,
            questionText = R.string.q4_text,
            imageRes = R.drawable.ribat_monastir,
            options = listOf(R.string.q4_op1, R.string.q4_op2, R.string.q4_op3, R.string.q4_op4),
            correctAnswerIndex = 0,
            difficulty = Difficulty.EASY,
            keyFact = R.string.q4_fact
        ),
        MonumentQuestion(
            id = 5,
            questionText = R.string.q5_text,
            imageRes = R.drawable.mosque_barber,
            options = listOf(R.string.q5_op1, R.string.q5_op2, R.string.q5_op3, R.string.q5_op4),
            correctAnswerIndex = 3,
            difficulty = Difficulty.MEDIUM,
            keyFact = R.string.q5_fact
        ),
        MonumentQuestion(
            id = 6,
            questionText = R.string.q6_text,
            imageRes = R.drawable.great_mosque_sousse,
            options = listOf(R.string.q6_op1, R.string.q6_op2, R.string.q6_op3, R.string.q6_op4),
            correctAnswerIndex = 1,
            difficulty = Difficulty.MEDIUM,
            keyFact = R.string.q6_fact
        ),
        MonumentQuestion(
            id = 7,
            questionText = R.string.q7_text,
            imageRes = R.drawable.kasbah_mosque_tunis,
            options = listOf(R.string.q7_op1, R.string.q7_op2, R.string.q7_op3, R.string.q7_op4),
            correctAnswerIndex = 2,
            difficulty = Difficulty.MEDIUM,
            keyFact = R.string.q7_fact
        ),
        MonumentQuestion(
            id = 8,
            questionText = R.string.q8_text,
            imageRes = R.drawable.great_mosque_mahdia,
            options = listOf(R.string.q8_op1, R.string.q8_op2, R.string.q8_op3, R.string.q8_op4),
            correctAnswerIndex = 0,
            difficulty = Difficulty.HARD,
            keyFact = R.string.q8_fact
        ),
        MonumentQuestion(
            id = 9,
            questionText = R.string.q9_text,
            imageRes = R.drawable.madrasa_slimania,
            options = listOf(R.string.q9_op1, R.string.q9_op2, R.string.q9_op3, R.string.q9_op4),
            correctAnswerIndex = 1,
            difficulty = Difficulty.MEDIUM,
            keyFact = R.string.q9_fact
        ),
        MonumentQuestion(
            id = 10,
            questionText = R.string.q10_text,
            imageRes = R.drawable.bardo_mosque,
            options = listOf(R.string.q10_op1, R.string.q10_op2, R.string.q10_op3, R.string.q10_op4),
            correctAnswerIndex = 3,
            difficulty = Difficulty.HARD,
            keyFact = R.string.q10_fact
        ),
        MonumentQuestion(
            id = 11,
            questionText = R.string.q11_text,
            imageRes = R.drawable.sidi_bou_said_mosque,
            options = listOf(R.string.q11_op1, R.string.q11_op2, R.string.q11_op3, R.string.q11_op4),
            correctAnswerIndex = 0,
            difficulty = Difficulty.EASY,
            keyFact = R.string.q11_fact
        ),
        MonumentQuestion(
            id = 12,
            questionText = R.string.q12_text,
            imageRes = R.drawable.zawia_sidi_qasim_jalizi,
            options = listOf(R.string.q12_op1, R.string.q12_op2, R.string.q12_op3, R.string.q12_op4),
            correctAnswerIndex = 2,
            difficulty = Difficulty.HARD,
            keyFact = R.string.q12_fact
        ),
        MonumentQuestion(
            id = 13,
            questionText = R.string.q13_text,
            imageRes = R.drawable.kairouan_city_gate,
            options = listOf(R.string.q13_op1, R.string.q13_op2, R.string.q13_op3, R.string.q13_op4),
            correctAnswerIndex = 1,
            difficulty = Difficulty.MEDIUM,
            keyFact = R.string.q13_fact
        ),
        MonumentQuestion(
            id = 14,
            questionText = R.string.q14_text,
            imageRes = R.drawable.sousse_ribat,
            options = listOf(R.string.q14_op1, R.string.q14_op2, R.string.q14_op3, R.string.q14_op4),
            correctAnswerIndex = 0,
            difficulty = Difficulty.MEDIUM,
            keyFact = R.string.q14_fact
        ),
        MonumentQuestion(
            id = 15,
            questionText = R.string.q15_text,
            imageRes = R.drawable.madrasa_bir_lhjar,
            options = listOf(R.string.q15_op1, R.string.q15_op2, R.string.q15_op3, R.string.q15_op4),
            correctAnswerIndex = 2,
            difficulty = Difficulty.HARD,
            keyFact = R.string.q15_fact
        )
    )
}