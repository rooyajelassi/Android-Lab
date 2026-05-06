package com.example.rooyajelassi.data

class QuizRepository {
    fun getIslamicHeritageQuestions(): List<MonumentQuestion> =
        IslamicHeritageData.questions
}