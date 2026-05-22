package com.cellphone.eix_it.screens.notifications

import android.os.Bundle
import android.widget.Button
import android.widget.Switch
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.cellphone.eix_it.R

class NotificationsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_notifications)

        val switchTaskReminders = findViewById<Switch>(R.id.switchTaskReminders)
        val switchBillReminders = findViewById<Switch>(R.id.switchBillReminders)
        val switchAppUpdates = findViewById<Switch>(R.id.switchAppUpdates)
        val switchEmailNotifications = findViewById<Switch>(R.id.switchEmailNotifications)
        val btnSaveNotifications = findViewById<Button>(R.id.btnSaveNotifications)
        val btnCancelNotifications = findViewById<Button>(R.id.btnCancelNotifications)

        // Save Settings
        btnSaveNotifications.setOnClickListener {
            val taskReminders = switchTaskReminders.isChecked
            val billReminders = switchBillReminders.isChecked
            val appUpdates = switchAppUpdates.isChecked
            val emailNotifications = switchEmailNotifications.isChecked


            Toast.makeText(this, "Settings saved!", Toast.LENGTH_SHORT).show()
            finish()
        }

        // Cancel
        btnCancelNotifications.setOnClickListener {
            finish()
        }
    }
}