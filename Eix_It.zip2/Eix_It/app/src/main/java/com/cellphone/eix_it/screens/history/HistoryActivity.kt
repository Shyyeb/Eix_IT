package com.cellphone.eix_it.screens.history

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.cellphone.eix_it.R
import com.cellphone.eix_it.data.ItemModel
import com.cellphone.eix_it.screens.dashboard.DashboardActivity
import com.cellphone.eix_it.screens.profile.ProfileActivity

class HistoryActivity : AppCompatActivity() {

    private lateinit var historyAdapter: HistoryAdapter
    private val historyList = mutableListOf(
        ItemModel(1, "Task One", "Completed: May 10"),
        ItemModel(2, "Task Two", "Completed: May 12"),
        ItemModel(3, "Electric Bill", "Completed: May 13"),
        ItemModel(4, "Task Three", "Completed: May 14"),
        ItemModel(5, "Water Bill", "Completed: May 15")
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_history)

        val listViewHistory = findViewById<ListView>(R.id.listViewHistory)
        val btnGoToDashboard = findViewById<Button>(R.id.btnGoToDashboard)
        val btnGoToProfile = findViewById<Button>(R.id.btnGoToProfile)

        // Setup adapter
        historyAdapter = HistoryAdapter(this, historyList)
        listViewHistory.adapter = historyAdapter

        // Click Listener
        listViewHistory.setOnItemClickListener { _, _, position, _ ->
            Toast.makeText(this, "Clicked: ${historyList[position].name}", Toast.LENGTH_SHORT).show()
        }

        // Long Click Listener (removes item)
        listViewHistory.setOnItemLongClickListener { _, _, position, _ ->
            historyAdapter.removeItem(position)
            Toast.makeText(this, "Removed from history", Toast.LENGTH_SHORT).show()
            true
        }

        // Navigate to Dashboard
        btnGoToDashboard.setOnClickListener {
            startActivity(Intent(this, DashboardActivity::class.java))
        }

        // Navigate to Profile
        btnGoToProfile.setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }
    }
}