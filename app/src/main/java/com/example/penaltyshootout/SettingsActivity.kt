package com.example.penaltyshootout

import android.media.SoundPool
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.RadioGroup
import android.widget.SeekBar
import androidx.appcompat.app.AppCompatActivity

class SettingsActivity : AppCompatActivity(), View.OnClickListener, SeekBar.OnSeekBarChangeListener {
    private lateinit var settings: PlayerSettings
    private lateinit var nameInput: EditText
    private lateinit var jerseyGroup: RadioGroup
    private lateinit var soundSeekBar: SeekBar
    private var soundPool = SoundPool.Builder().build()
    private  var testSound : Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)

        settings = PlayerSettings(this)
        nameInput = findViewById(R.id.player_name)
        jerseyGroup = findViewById(R.id.jersey_group)
        soundSeekBar = findViewById(R.id.seekbar)
        soundSeekBar.setOnSeekBarChangeListener(this)
        testSound = soundPool.load(this, R.raw.test, 1)
        if (savedInstanceState == null) {
            nameInput.setText(settings.getPlayerName())
            soundSeekBar.setProgress(settings.getSoundProgress())

            if (settings.isBlueJersey()) {
                jerseyGroup.check(R.id.blue_jersey)
            } else {
                jerseyGroup.check(R.id.red_jersey)
            }
        }
        val saveButton = findViewById<Button>(R.id.save_settings)
        saveButton.setOnClickListener(this)
    }

    override fun onProgressChanged(
        seekBar: SeekBar, progress: Int, fromUser: Boolean
    ) {
    }

    override fun onStartTrackingTouch(seekBar: SeekBar) {
    }

    override fun onStopTrackingTouch(seekBar: SeekBar) {
        // Play the preview at seekBar.progress / 100f.
        val volume = seekBar.progress / 100f
        soundPool.play(testSound, volume, volume, 1, 0, 1f)
    }

    override fun onClick(v: View?) {
        if (v?.id == R.id.save_settings) {
            settings.saveSettings(nameInput.text.toString(), jerseyGroup.checkedRadioButtonId == R.id.blue_jersey, soundSeekBar.progress)
            finish()
        }
    }
}