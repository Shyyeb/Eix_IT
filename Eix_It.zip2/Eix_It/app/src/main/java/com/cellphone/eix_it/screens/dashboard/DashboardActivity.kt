package com.cellphone.eix_it.screens.dashboard

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ListView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.cellphone.eix_it.R
import com.cellphone.eix_it.adapter.CustomAdapter
import com.cellphone.eix_it.data.ItemModel
import com.cellphone.eix_it.screens.addtask.AddTaskActivity
import com.cellphone.eix_it.screens.history.HistoryActivity
import com.cellphone.eix_it.screens.login.LoginActivity
import com.cellphone.eix_it.screens.profile.ProfileActivity

class DashboardActivity : AppCompatActivity() {

    private lateinit var taskAdapter: CustomAdapter
    private lateinit var billAdapter: CustomAdapter

    private val taskList = mutableListOf(
        ItemModel(1, "Task One", "Due: May 20"),
        ItemModel(2, "Task Two", "Due: May 22"),
        ItemModel(3, "Task Three", "Due: May 25")
    )

    private val billList = mutableListOf(
        ItemModel(1, "Electric Bill", "Due: May 18"),
        ItemModel(2, "Water Bill", "Due: May 20"),
        ItemModel(3, "Internet Bill", "Due: May 23")
    )

    // ActivityResultLauncher for Add Task
    private val addTaskLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == RESULT_OK) {
            val taskName = result.data?.getStringExtra("TASK_NAME") ?: return@registerForActivityResult
            val taskDueDate = result.data?.getStringExtra("TASK_DUE_DATE") ?: ""
            val newId = taskList.size + 1
            taskAdapter.addItem(ItemModel(newId, taskName, taskDueDate))
            Toast.makeText(this, "Task added: $taskName", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        val btnGoToProfile = findViewById<Button>(R.id.btnGoToProfile)
        val btnGoToHistory = findViewById<Button>(R.id.btnGoToHistory)
        val btnGoToAddTask = findViewById<Button>(R.id.btnGoToAddTask)
        val btnLogout = findViewById<Button>(R.id.btnLogout)
        val listViewTasks = findViewById<ListView>(R.id.listViewTasks)
        val listViewBills = findViewById<ListView>(R.id.listViewBills)

        // Setup Task adapter
        taskAdapter = CustomAdapter(this, taskList)
        listViewTasks.adapter = taskAdapter

        // Setup Bill adapter
        billAdapter = CustomAdapter(this, billList)
        listViewBills.adapter = billAdapter

        // Task Click Listener
        listViewTasks.setOnItemClickListener { _, _, position, _ ->
            Toast.makeText(this, "Clicked: ${taskList[position].name}", Toast.LENGTH_SHORT).show()
        }

        // Task Long Click Listener
        listViewTasks.setOnItemLongClickListener { _, _, position, _ ->
            taskAdapter.removeItem(position)
            Toast.makeText(this, "Task removed", Toast.LENGTH_SHORT).show()
            true
        }

        // Bill Click Listener
        listViewBills.setOnItemClickListener { _, _, position, _ ->
            Toast.makeText(this, "Clicked: ${billList[position].name}", Toast.LENGTH_SHORT).show()
        }

        // Bill Long Click Listener
        listViewBills.setOnItemLongClickListener { _, _, position, _ ->
            billAdapter.removeItem(position)
            Toast.makeText(this, "Bill removed", Toast.LENGTH_SHORT).show()
            true
        }

        // Navigate to Profile
        btnGoToProfile.setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }

        // Navigate to Add Task using launcher
        btnGoToAddTask.setOnClickListener {
            addTaskLauncher.launch(Intent(this, AddTaskActivity::class.java))
        }

        // Navigate to History
        btnGoToHistory.setOnClickListener {
            startActivity(Intent(this, HistoryActivity::class.java))
        }

        // Logout
        btnLogout.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
        }
    }
}