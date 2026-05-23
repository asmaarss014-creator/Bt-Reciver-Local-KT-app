// MessageAdapter.kt
// app/src/main/java/com/example/bluetoothnotify/MessageAdapter.kt

package com.example.bluetoothnotify

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class MessageAdapter(
    private val messages: List<Message>
) : RecyclerView.Adapter<MessageAdapter.MessageViewHolder>() {

    inner class MessageViewHolder(view: View)
        : RecyclerView.ViewHolder(view) {

        val tvMessage: TextView =
            view.findViewById(R.id.tvMessage)
    }

    override fun getItemViewType(position: Int): Int {

        return if (messages[position].isMine) 1 else 0
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): MessageViewHolder {

        val layout = if (viewType == 1) {
            R.layout.item_message_me
        } else {
            R.layout.item_message_friend
        }

        val view = LayoutInflater
            .from(parent.context)
            .inflate(layout, parent, false)

        return MessageViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: MessageViewHolder,
        position: Int
    ) {

        holder.tvMessage.text =
            messages[position].text
    }

    override fun getItemCount(): Int {

        return messages.size
    }
}
