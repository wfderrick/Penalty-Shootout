package com.example.penaltyshootout

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class GameActivity : AppCompatActivity() {

    private lateinit var gameView: GameView

    override fun onCreate(savedInstanceState: Bundle?){
        super.onCreate(savedInstanceState)

        var intent : Intent = Intent(this, Game::class.java)
        startActivity(intent)
        //setContentView(gameView)
        finish()
    }
}