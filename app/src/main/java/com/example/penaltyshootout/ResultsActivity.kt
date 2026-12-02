package com.example.penaltyshootout

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ResultsActivity : AppCompatActivity(), View.OnClickListener {
    private lateinit var round: RoundResult

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val playerName = intent.getStringExtra(RoundResult.EXTRA_PLAYER_NAME)
        val outcomes = intent.getStringArrayExtra(RoundResult.EXTRA_OUTCOMES)

        if (playerName == null || outcomes == null) {
            Toast.makeText(this, "No round results available.", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        try {
            round = RoundResult(playerName, outcomes)
        } catch (error: IllegalArgumentException) {
            Toast.makeText(this, "Invalid round results.", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        setContentView(R.layout.activity_results)
        val playerText = findViewById<TextView>(R.id.result_player)
        val scoreText = findViewById<TextView>(R.id.result_score)
        val shotsText = findViewById<TextView>(R.id.result_shots)
        playerText.text = round.getPlayerName()
        scoreText.text = "Goals: " + round.getGoals().toString() + " / " + round.getShotCount().toString()
        var summary = ""

        for (i in 0 until round.getShotCount()) {
            summary += "Shot " + (i + 1).toString() + ": " + round.getOutcome(i) + "\n"
        }
        shotsText.text = summary.trimEnd()
        shotsText.text = summary.trimEnd()
        findViewById<Button>(R.id.replay_button).setOnClickListener(this)
        findViewById<Button>(R.id.home_button).setOnClickListener(this)
    }

    override fun onClick(v: View?) {
        when (v?.id) {
            R.id.replay_button -> {
                startActivity(Intent(this, Game::class.java))
                finish()
            }

            R.id.home_button -> {
                val homeIntent = Intent(this, MainActivity::class.java)
                homeIntent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
                startActivity(homeIntent)
                finish()
            }
        }
    }
}