package com.example.penaltyshootout

class RoundResult(private val playerName: String, shotOutcomes: Array<String>) {
    private val outcomes = Array<String>(5, { "" })

    init {
        if (shotOutcomes.size != 5) {
            throw IllegalArgumentException("A finished round must contain five shots.")
        }

        for (i in 0 until 5) {
            val outcome = shotOutcomes[i]
            if (outcome != "Goal" && outcome != "Saved" && outcome != "Miss") {
                throw IllegalArgumentException("Each outcome must be Goal, Saved, or Miss.")
            }
            outcomes[i] = outcome
        }
    }

    fun getPlayerName(): String {
        return playerName
    }

    fun getGoals(): Int {
        var goals = 0

        for (outcome in outcomes) {
            if (outcome == "Goal") {
                goals++
            }
        }

        return goals
    }

    fun getShareMessage() : String {
        return getPlayerName() + " scored " + getGoals().toString() + " goals in Penalty Shootout. Can you beat my score?"
    }

    fun getShotCount(): Int {
        return outcomes.size
    }

    fun getOutcome(index: Int): String {
        return outcomes[index]
    }

    fun getOutcomes(): Array<String> {
        val result = Array<String>(5, { "" })
        for (i in 0 until outcomes.size) {
            result[i] = outcomes[i]
        }

        return result
    }

    companion object {
        const val EXTRA_PLAYER_NAME = "round_player_name"
        const val EXTRA_OUTCOMES = "round_outcomes"
    }
}