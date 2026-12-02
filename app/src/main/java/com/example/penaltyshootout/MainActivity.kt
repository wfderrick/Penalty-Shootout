package com.example.penaltyshootout

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.penaltyshootout.R.id
import com.example.penaltyshootout.R.id.*
import kotlin.jvm.java

class MainActivity : AppCompatActivity(), View.OnClickListener {

    private lateinit var playButton : TextView
    private lateinit var leaderboardView : LeaderboardView
    private lateinit var leaderboardButton : TextView
    private lateinit var recyclerView : RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        playButton = findViewById<TextView>(play_button)
        leaderboardButton = findViewById<TextView>(leaderboard_button)
        leaderboardButton.setOnClickListener(this)
        playButton.setOnClickListener(this)
        findViewById<TextView>(R.id.settings_button).setOnClickListener(this)
    }

    override fun onClick(v : View?){
        when (v?.id){
            play_button -> { startPlay() }
            leaderboard_button -> { openLeaderboard() }
            R.id.settings_button -> {
                startActivity(Intent(this, SettingsActivity::class.java))
            }
        }
    }

    fun startPlay(){
        var intent = Intent(this, Game::class.java)
        startActivity(intent)
    }

    fun openLeaderboard(){
        setContentView(R.layout.leaderboard)
        recyclerView = findViewById(id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)
<<<<<<< Updated upstream
        recyclerView.adapter = MyAdapter(emptyList<ItemModel>())
=======
        var getRes = leaderboard.getLeaderboard()
        if(getRes.get(0).get(1) == ""){
            getRes = List<List<String>>(20, {List<String>(3, {"0"})})
        }
        recyclerView.adapter = MyAdapter(getRes)
>>>>>>> Stashed changes
    }
}