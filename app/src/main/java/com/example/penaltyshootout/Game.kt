package com.example.penaltyshootout

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class Game : AppCompatActivity() {
    private lateinit var gameView : GameView
    private lateinit var settings : PlayerSettings
    private lateinit var model : GameModel


    override fun onCreate(savedInstanceState : Bundle?) {
        super.onCreate(savedInstanceState)
        settings = PlayerSettings(this)
        val volume = settings.getSoundProgress().coerceIn(0, 100) / 100f
        model = GameModel(this, volume)
        model.loadSounds()
        gameView = GameView(this)
        setContentView(gameView)
    }

    fun shoot(x : Float, y : Float) {
        model.shoot(x, y)
        gameView.postInvalidate()
    }

    fun nextShot() {
        if (!model.isWaitingForNext()) {
            return
        }

        if (model.isRoundFinished()) {
            finishedRound = model.getRoundResult(settings.getPlayerName())

            MainActivity.leaderboard.newScore(
                settings.getPlayerName(),
                model.getGoals(),
                MainActivity.databaseRef
            )

            var intent : Intent = Intent(this, ResultsActivity::class.java)
            startActivity(intent)
            finish()
            return
        }

        model.nextShot()
        gameView.postInvalidate()
    }

    fun getGoals() : Int {
        return model.getGoals()
    }

    fun getShotNumber() : Int {
        return model.getShotNumber()
    }

    fun getMessage() : String {
        return model.getMessage()
    }

    fun isWaitingForNext() : Boolean {
        return model.isWaitingForNext()
    }

    fun isRoundFinished() : Boolean {
        return model.isRoundFinished()
    }

    fun getKeeperSection() : Int {
        return model.getKeeperSection()
    }

    fun getTargetX() : Float {
        return model.getTargetX()
    }

    fun getTargetY() : Float {
        return model.getTargetY()
    }

    fun getPlayerName() : String {
        return settings.getPlayerName()
    }

    fun getJerseyColor() : Int {
        return settings.getJerseyColor()
    }

    companion object {
        var finishedRound: RoundResult? = null

    }
}