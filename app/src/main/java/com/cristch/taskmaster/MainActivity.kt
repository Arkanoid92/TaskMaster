package com.cristch.taskmaster

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.Spinner
import android.widget.ArrayAdapter
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView


class MainActivity : AppCompatActivity() {
    private lateinit var spinner: Spinner
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: ItemAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        // Spinner
        spinner = findViewById(R.id.spinnerOpciones)
        val opciones = listOf("Opción 1", "Opción 2", "Opción 3")
        val spinnerAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, opciones)
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinner.adapter = spinnerAdapter

        // RecyclerView
        recyclerView = findViewById(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)

        val items = listOf(
            Item("Título 1", "Descripción 1"),
            Item("Título 2", "Descripción 2"),
            Item("Título 3", "Descripción 3")
        )

        adapter = ItemAdapter(items)
        recyclerView.adapter = adapter
    }
}