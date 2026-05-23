// DeviceActivity.kt
// app/src/main/java/com/example/bluetoothnotify/DeviceActivity.kt

package com.example.bluetoothnotify

import android.bluetooth.BluetoothAdapter
import android.bluetooth.BluetoothDevice
import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity

class DeviceActivity : AppCompatActivity() {

    private lateinit var listView: ListView

    private val devices = ArrayList<BluetoothDevice>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_device)

        listView = findViewById(R.id.listView)

        val bluetoothAdapter =
            BluetoothAdapter.getDefaultAdapter()

        val paired =
            bluetoothAdapter.bondedDevices

        val names = ArrayList<String>()

        paired.forEach {

            devices.add(it)

            names.add(
                "${it.name}\n${it.address}"
            )
        }

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_list_item_1,
            names
        )

        listView.adapter = adapter

        listView.setOnItemClickListener { _, _, position, _ ->

            val device = devices[position]

            SelectedDevice.device = device

            startActivity(
                Intent(this, ChatActivity::class.java)
            )
        }
    }
}
