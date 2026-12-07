package com.example.penaltyshootout

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class GameActivity : AppCompatActivity() {

    private lateinit var gameView: GameView

    override fun onCreate(savedInstanceState: Bundle?){
        super.onCreate(savedInstanceState)

        var width : Int = resources.displayMetrics.widthPixels
        var height : Int = resources.displayMetrics.heightPixels


        gameView = GameView(this, width, height)
        setContentView( gameView )
    }
}