package com.plaqueta.powerreceiver

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.widget.Toast


class PowerReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {

        val action = intent.action
        val toastMessage = when(action){
            Intent.ACTION_POWER_DISCONNECTED -> "Cabo de energia fora"
            Intent.ACTION_POWER_CONNECTED -> "Cabo conectado"
            else -> ""
        }
        if (toastMessage.isNotEmpty()){
            Toast.makeText(context, toastMessage, Toast.LENGTH_SHORT).show()
        }
    }
}