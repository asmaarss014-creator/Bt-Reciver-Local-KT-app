// BluetoothService.kt
// app/src/main/java/com/example/bluetoothnotify/BluetoothService.kt

package com.example.bluetoothnotify

import android.bluetooth.BluetoothAdapter
import android.bluetooth.BluetoothDevice
import android.bluetooth.BluetoothServerSocket
import android.bluetooth.BluetoothSocket
import java.io.InputStream
import java.io.OutputStream
import java.util.UUID
import kotlin.concurrent.thread

object BluetoothService {

    private val bluetoothAdapter =
        BluetoothAdapter.getDefaultAdapter()

    private val uuid: UUID =
        UUID.fromString("12345678-1234-1234-1234-123456789abc")

    private var socket: BluetoothSocket? = null

    private var input: InputStream? = null
    private var output: OutputStream? = null

    fun startServer(
        onConnected: () -> Unit,
        onMessage: (String) -> Unit
    ) {

        thread {

            try {

                val serverSocket: BluetoothServerSocket? =
                    bluetoothAdapter.listenUsingRfcommWithServiceRecord(
                        "BT_NOTIFY",
                        uuid
                    )

                socket = serverSocket?.accept()

                input = socket?.inputStream
                output = socket?.outputStream

                onConnected()

                listen(onMessage)

            } catch (_: Exception) {

            }
        }
    }

    fun connect(
        device: BluetoothDevice,
        onConnected: () -> Unit,
        onMessage: (String) -> Unit
    ) {

        thread {

            try {

                socket =
                    device.createRfcommSocketToServiceRecord(uuid)

                bluetoothAdapter.cancelDiscovery()

                socket?.connect()

                input = socket?.inputStream
                output = socket?.outputStream

                onConnected()

                listen(onMessage)

            } catch (_: Exception) {

            }
        }
    }

    fun send(message: String) {

        thread {

            try {

                output?.write(message.toByteArray())

            } catch (_: Exception) {

            }
        }
    }

    private fun listen(
        onMessage: (String) -> Unit
    ) {

        thread {

            val buffer = ByteArray(1024)

            while (true) {

                try {

                    val bytes =
                        input?.read(buffer) ?: -1

                    if (bytes > 0) {

                        val message =
                            String(buffer, 0, bytes)

                        onMessage(message)
                    }

                } catch (_: Exception) {

                    break
                }
            }
        }
    }
}
