package com.example.penaltyshootout

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.RadioGroup
import androidx.appcompat.app.AppCompatActivity

class SettingsActivity : AppCompatActivity(), View.OnClickListener {
    private lateinit var settings: PlayerSettings
    private lateinit var nameInput: EditText
    private lateinit var jerseyGroup: RadioGroup
    private lateinit var soundCheckBox: CheckBox

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)

        settings = PlayerSettings(this)
        nameInput = findViewById(R.id.player_name)
        jerseyGroup = findViewById(R.id.jersey_group)
        soundCheckBox = findViewById(R.id.sound_enabled)

        if (savedInstanceState == null) {
            nameInput.setText(settings.getPlayerName())
            soundCheckBox.isChecked = settings.isSoundEnabled()

            if (settings.isBlueJersey()) {
                jerseyGroup.check(R.id.blue_jersey)
            } else {
                jerseyGroup.check(R.id.red_jersey)
            }
        }
        val saveButton = findViewById<Button>(R.id.save_settings)
        saveButton.setOnClickListener(this)
    }

    override fun onClick(v: View?) {
        if (v?.id == R.id.save_settings) {
            settings.saveSettings(nameInput.text.toString(), jerseyGroup.checkedRadioButtonId == R.id.blue_jersey, soundCheckBox.isChecked)
            finish()
        }
    }
}