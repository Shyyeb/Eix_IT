package com.cellphone.eix_it.screens.addtask

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.cellphone.eix_it.R
import com.cellphone.eix_it.screens.dashboard.DashboardActivity
import com.cellphone.eix_it.screens.profile.ProfileActivity

class AddTaskActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_task)

        val etTaskTitle = findViewById<EditText>(R.id.etTaskTitle)
        val etCategory = findViewById<EditText>(R.id.etCategory)
        val etDueDate = findViewById<EditText>(R.id.etDueDate)
        val etDescription = findViewById<EditText>(R.id.etDescription)
        val btnSaveTask = findViewById<Button>(R.id.btnSaveTask)
        val btnGoToDashboard = findViewById<Button>(R.id.btnGoToDashboard)
        val btnGoToProfile = findViewById<Button>(R.id.btnGoToProfile)

        // Save Task and send back to Dashboard
        btnSaveTask.setOnClickListener {
            val title = etTaskTitle.text.toString().trim()
            val category = etCategory.text.toString().trim()
            val dueDate = etDueDate.text.toString().trim()

            if (title.isEmpty()) {
                Toast.makeText(this, "Please enter a task title", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (dueDate.isEmpty()) {
                Toast.makeText(this, "Please enter a due date", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Send data back to Dashboard
            val resultIntent = Intent()
            resultIntent.putExtra("TASK_NAME", title)
            resultIntent.putExtra("TASK_DUE_DATE", "Due: $dueDate")
            setResult(Activity.RESULT_OK, resultIntent)

            Toast.makeText(this, "Task saved: $title", Toast.LENGTH_SHORT).show()
            finish()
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