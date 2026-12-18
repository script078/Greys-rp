package com.angelsoprano.rplauncher

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val title = findViewById<TextView>(R.id.titleText)
        val nickInput = findViewById<EditText>(R.id.nickInput)
        val passInput = findViewById<EditText>(R.id.passInput)
        val loginButton = findViewById<Button>(R.id.loginButton)

        title.text = getString(R.string.app_name)

        loginButton.setOnClickListener {
            val nick = nickInput.text.toString().trim()
            val pass = passInput.text.toString().trim()

            if (nick.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this, "Введите ник и пароль", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // TODO: здесь — запрос авторизации к серверу (REST/WebSocket)
            Toast.makeText(this, "Вход: $nick", Toast.LENGTH_SHORT).show()

            val intent = Intent(this, ServerListActivity::class.java)
            intent.putExtra("nick", nick)
            startActivity(intent)
        }
    }
}
