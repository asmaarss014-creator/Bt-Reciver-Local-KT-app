// UsernameActivity.kt
// app/src/main/java/com/example/bluetoothnotify/UsernameActivity.kt

package com.example.bluetoothnotify

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class UsernameActivity : AppCompatActivity() {

    private lateinit var etUsername: EditText
    private lateinit var btnContinue: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val prefs: SharedPreferences =
            getSharedPreferences("app", MODE_PRIVATE)

        val savedUsername =
            prefs.getString("username", null)

        // Skip login if username already exists
        if (savedUsername != null) {

            startActivity(
                Intent(this, ChatActivity::class.java)
            )

            finish()
            return
        }

        setContentView(R.layout.activity_username)

        etUsername = findViewById(R.id.etUsername)
        btnContinue = findViewById(R.id.btnContinue)

        btnContinue.setOnClickListener {

            val username =
                etUsername.text.toString().trim()

            if (username.isNotEmpty()) {

                prefs.edit()
                    .putString("username", username)
                    .apply()

                startActivity(
                    Intent(this, ChatActivity::class.java)
                )

                finish()
            }
        }
    }
}
