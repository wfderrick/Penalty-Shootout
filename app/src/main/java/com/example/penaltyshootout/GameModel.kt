package com.example.penaltyshootout

import android.content.Context
import android.media.SoundPool

class GameModel() {
    private lateinit var context : Context
    private var volume = 0F
    private var outcomes : ArrayList<String> = ArrayList()
    private var keeperSection : Int = 1
    private var targetX : Float = -1f
    private var targetY : Float = -1f
    private var waitingForNext : Boolean = false
    private var soundPool = SoundPool.Builder().build()
    private var goalSound : Int = 0
    private var savedSound : Int = 0

    constructor(context : Context, volume : Float) : this() {
        this.context = context
        this.volume = volume
    }
    fun loadSounds(){
        goalSound = soundPool.load(context, R.raw.cheer, 1)
        savedSound = soundPool.load(context, R.raw.sad, 1)
    }
    fun shoot (x : Float , y : Float) {
        if (waitingForNext || outcomes.size >= 5) {
            return
        }
        targetX = x
        targetY = y
        keeperSection = (0..2).random()

        var outcome : String = "Miss"
        // basically divides the goal into 3rds and checks if the shot 3rd matches keeper third
        if (x >= 0f && x <= 1f && y >= 0f && y <= 1f) {
            var shotSection : Int = 1

            if (x < 1f / 3f)
                shotSection = 0
            else if (x > 2f / 3f)
                shotSection = 2

            if (shotSection == keeperSection) {
                outcome = "Saved"
                soundPool.play(savedSound, volume, volume, 1, 0, 1f)
            }else {
                outcome = "Goal"
                soundPool.play(goalSound, volume, volume, 1, 0, 1f)
            }
        }
        outcomes.add(outcome)
        waitingForNext = true
    }

    fun nextShot() {
        if (!waitingForNext || isRoundFinished())
            return

        keeperSection = 1
        targetX = -1f
        targetY = -1f
        waitingForNext = false
    }

    fun getGoals() : Int {
        var goals : Int = 0

        for (outcome in outcomes) {
            if (outcome == "Goal")
                goals++
        }

        return goals
    }

    fun getShotNumber() : Int {
        if (waitingForNext)
            return outcomes.size
        return outcomes.size + 1
    }

    fun getMessage() : String {
        if (waitingForNext)
            return outcomes[outcomes.size - 1]

        return "Tap a spot inside the goal"
    }

    fun isWaitingForNext() : Boolean {
        return waitingForNext
    }

    fun isRoundFinished() : Boolean {
        return outcomes.size == 5
    }
    fun getKeeperSection() : Int {
        return keeperSection
    }

    fun getTargetX() : Float {
        return targetX
    }
    fun getTargetY() : Float {
        return targetY
    }

    fun getRoundResult(playerName: String) : RoundResult {
        return RoundResult(playerName, outcomes.toTypedArray())
    }
}
