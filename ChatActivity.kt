// ChatActivity.kt
// app/src/main/java/com/example/bluetoothnotify/ChatActivity.kt

package com.example.bluetoothnotify

import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ChatActivity : AppCompatActivity() {

    private lateinit var tvUsername: TextView
    private lateinit var etMessage: EditText
    private lateinit var btnSend: Button
    private lateinit var recyclerMessages: RecyclerView

    private lateinit var adapter: MessageAdapter

    private val messages = ArrayList<Message>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_chat)

        tvUsername = findViewById(R.id.tvUsername)
        etMessage = findViewById(R.id.etMessage)
        btnSend = findViewById(R.id.btnSend)
        recyclerMessages = findViewById(R.id.recyclerMessages)

        val prefs: SharedPreferences =
            getSharedPreferences("app", MODE_PRIVATE)

        val username =
            prefs.getString("username", "User")

        tvUsername.text = username

        adapter = MessageAdapter(messages)

        recyclerMessages.layoutManager =
            LinearLayoutManager(this)

        recyclerMessages.adapter = adapter

        btnSend.setOnClickListener {

            val text =
                etMessage.text.toString().trim()

            if (text.isNotEmpty()) {

                messages.add(
                    Message(text, true)
                )

                adapter.notifyItemInserted(
                    messages.size - 1
                )

                recyclerMessages.scrollToPosition(
                    messages.size - 1
                )

                etMessage.text.clear()
            }
        }
    }
}
