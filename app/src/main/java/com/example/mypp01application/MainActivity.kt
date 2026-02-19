package com.example.mypp01application

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

    }
    fun openDirectory(view: android.view.View) {
        startActivity(Intent(this, DirectoryActivity::class.java))
    }

    fun openSchedule(view: android.view.View) {
        startActivity(Intent(this, ScheduleActivity::class.java))
    }

    fun openNotes(view: android.view.View) {
        startActivity(Intent(this, NotesActivity::class.java))
    }
}