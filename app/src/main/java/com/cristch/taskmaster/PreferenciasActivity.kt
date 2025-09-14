package com.cristch.taskmaster

import android.os.Bundle
import android.widget.CheckBox
import android.widget.ImageView
import android.widget.ProgressBar
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.RatingBar
import androidx.appcompat.app.AppCompatActivity


class PreferenciasActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_preferencias)

        val checkRecordar: CheckBox = findViewById(R.id.checkRecordar)
        val radioGroup: RadioGroup = findViewById(R.id.radioGroup)
        val progressBar: ProgressBar = findViewById(R.id.progressBar)
        val ratingBar: RatingBar = findViewById(R.id.ratingBar)
        val imgDecorativa: ImageView = findViewById(R.id.imgDecorativa)

        // Aquí podrías manejar eventos, por ejemplo:
        checkRecordar.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                progressBar.progress += 10
            }
        }
    }
}