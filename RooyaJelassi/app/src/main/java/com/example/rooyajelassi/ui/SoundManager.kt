package com.example.rooyajelassi.ui

import android.content.Context
import android.media.MediaPlayer
import com.example.rooyajelassi.R

class SoundManager(private val context: Context) {
    private var correctPlayer: MediaPlayer? = null
    private var wrongPlayer: MediaPlayer? = null

    fun playCorrect() {
        correctPlayer?.release()
        correctPlayer = MediaPlayer.create(context, R.raw.correct_sound)
        correctPlayer?.start()
    }

    fun playWrong() {
        wrongPlayer?.release()
        wrongPlayer = MediaPlayer.create(context, R.raw.wrong_sound)
        wrongPlayer?.start()
    }

    fun release() {
        correctPlayer?.release()
        wrongPlayer?.release()
    }
}