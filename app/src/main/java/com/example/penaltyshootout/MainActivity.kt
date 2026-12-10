package com.example.penaltyshootout

import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.penaltyshootout.R.id.*
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdSize
import com.google.android.gms.ads.AdView
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase
import kotlin.jvm.java

class MainActivity : AppCompatActivity(), View.OnClickListener {

//    private lateinit var leaderboard : Leaderboard
    private lateinit var leaderboardButton : TextView
    private lateinit var home : TextView
    private lateinit var play : TextView
    private lateinit var playButton : TextView
    private lateinit var recyclerView : RecyclerView
    private lateinit var pref : SharedPreferences
    companion object {
        lateinit var leaderboard: Leaderboard
        lateinit var databaseRef: DatabaseReference
    }

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        pref = this.getSharedPreferences(this.packageName + "_preferences", Context.MODE_PRIVATE )
        databaseRef = FirebaseDatabase.getInstance().getReference("leaderboard")
        leaderboard = Leaderboard(this, databaseRef)
        databaseRef.addValueEventListener(leaderboard)
        leaderboard.start()
        playButton = findViewById<TextView>(play_button)
        leaderboardButton = findViewById<TextView>(leaderboard_button)
        leaderboardButton.setOnClickListener(this)
        playButton.setOnClickListener(this)
        findViewById<TextView>(R.id.settings_button).setOnClickListener(this)

        var adView = AdView(this)
        adView.setAdSize(AdSize(AdSize.FULL_WIDTH, AdSize.AUTO_HEIGHT))
        adView.adUnitId = "ca-app-pub-3940256099942544/6300978111"
        var request =  AdRequest.Builder().addKeyword("sports").addKeyword("soccer").build()
        var adLayout = findViewById<LinearLayout>(R.id.ad_view)
        adLayout.addView(adView)
        adView.loadAd(request)
    }

    override fun onClick(v : View?){
        when (v?.id){
            play_button -> { startPlay() }
            leaderboard_button -> { openLeaderboard() }
            R.id.play -> { startPlay() }
            R.id.home -> { setContentView(R.layout.activity_main)
                playButton = findViewById<TextView>(play_button)
                leaderboardButton = findViewById<TextView>(leaderboard_button)
                leaderboardButton.setOnClickListener(this)
                playButton.setOnClickListener(this)
                findViewById<TextView>(R.id.settings_button).setOnClickListener(this)
                var adView = AdView(this)
                adView.setAdSize(AdSize(AdSize.FULL_WIDTH, AdSize.AUTO_HEIGHT))
                adView.adUnitId = "ca-app-pub-3940256099942544/6300978111"
                var request =  AdRequest.Builder().addKeyword("sports").addKeyword("soccer").build()
                var adLayout = findViewById<LinearLayout>(R.id.ad_view)
                adLayout.addView(adView)
                adView.loadAd(request)}
            R.id.settings_button -> {
                startActivity(Intent(this, SettingsActivity::class.java))
            }
        }
    }


    fun startPlay(){
        var intent = Intent(this, GameActivity::class.java)
        startActivity(intent)
    }

    fun openLeaderboard(){
        setContentView(R.layout.leaderboard)
        recyclerView = findViewById(R.id.recyclerView)
        home = findViewById<TextView>(R.id.home)
        play = findViewById<TextView>(R.id.play)
        home.setOnClickListener(this)
        play.setOnClickListener(this)
        recyclerView.layoutManager = LinearLayoutManager(this)
        var getRes = leaderboard.getLeaderboard()
        if(getRes.get(0).get(1) == ""){
            getRes = List<List<String>>(20, {List<String>(3, {"0"})})
        }
        recyclerView.adapter = MyAdapter(getRes)
    }
}