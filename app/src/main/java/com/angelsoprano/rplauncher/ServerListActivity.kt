package com.angelsoprano.rplauncher

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ListView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

data class ServerInfo(val name: String, val ip: String, val players: String)

class ServerListActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_server_list)

        val nick = intent.getStringExtra("nick") ?: "Player"
        findViewById<TextView>(R.id.welcomeText).text = "Добро пожаловать, $nick"

        val servers = listOf(
            ServerInfo("RP Mobile | Angel_Soprano", "127.0.0.1:7777", "0/10")
        )

        val listView = findViewById<ListView>(R.id.serverListView)
        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_list_item_2,
            android.R.id.text1,
            servers.map { "${it.name}  [${it.players}]" }
        )
        listView.adapter = adapter

        listView.setOnItemClickListener { _, _, position, _ ->
            val server = servers[position]
            Toast.makeText(this, "Подключение к ${server.ip}...", Toast.LENGTH_SHORT).show()
            // TODO: здесь запускается игровой движок CR-MP с параметрами подключения
        }
    }
}
