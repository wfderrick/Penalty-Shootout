package com.example.penaltyshootout

import android.content.Context
import android.graphics.Color

class PlayerSettings(context: Context) {
    private val preferences = context.getSharedPreferences("player_settings", Context.MODE_PRIVATE)
    fun getPlayerName(): String {
        return preferences.getString("player_name", "Player") ?: "Player"
    }

    fun isBlueJersey(): Boolean {
        return preferences.getBoolean("blue_jersey", true)
    }

    fun getJerseyColor(): Int {
        if (isBlueJersey()) {
            return Color.BLUE
        }
        return Color.RED
    }

    fun isSoundEnabled(): Boolean {
        return preferences.getBoolean("sound_enabled", true)
    }

    fun saveSettings(name: String, blueJersey: Boolean, soundEnabled: Boolean) {
        var savedName = name.trim()
        if (savedName.isEmpty()) {
            savedName = "Player"
        }

        val editor = preferences.edit()
        editor.putString("player_name", savedName)
        editor.putBoolean("blue_jersey", blueJersey)
        editor.putBoolean("sound_enabled", soundEnabled)
        editor.apply()
    }
}
