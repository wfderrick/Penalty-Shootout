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

        var finished: RoundResult? = Game.finishedRound

        if (finished == null) {
            Toast.makeText(
                this,
                "No round results available.",
                Toast.LENGTH_SHORT
            ).show()
            finish()
            return
        }

        round = finished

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
        findViewById<Button>(R.id.share_score_button).setOnClickListener(this)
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
            R.id.share_score_button -> {
                shareScore()
            }
        }
    }

    private fun shareScore(){
        val shareIntent = Intent(Intent.ACTION_SEND)
        shareIntent.type = "text/plain"
        shareIntent.putExtra(Intent.EXTRA_SUBJECT, "My Penalty Shootout score")
        shareIntent.putExtra(Intent.EXTRA_TEXT, round.getShareMessage())
        val chooser = Intent.createChooser(shareIntent, "Share your score")
        try {
            startActivity(chooser)
        }
        catch (error: android.content.ActivityNotFoundException){
            Toast.makeText(this, "No sharing app is available.", Toast.LENGTH_SHORT).show()
        }
    }
}