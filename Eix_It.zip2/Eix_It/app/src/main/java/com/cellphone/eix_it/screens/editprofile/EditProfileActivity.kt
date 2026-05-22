package com.cellphone.eix_it.screens.editprofile

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.cellphone.eix_it.R
import com.cellphone.eix_it.screens.profile.ProfileActivity

class EditProfileActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_edit_profile)

        val etEditUsername = findViewById<EditText>(R.id.etEditUsername)
        val etEditEmail = findViewById<EditText>(R.id.etEditEmail)
        val etEditPhone = findViewById<EditText>(R.id.etEditPhone)
        val btnSaveProfile = findViewById<Button>(R.id.btnSaveProfile)
        val btnCancelEdit = findViewById<Button>(R.id.btnCancelEdit)

        // Save Changes
        btnSaveProfile.setOnClickListener {
            val username = etEditUsername.text.toString().trim()
            val email = etEditEmail.text.toString().trim()
            val phone = etEditPhone.text.toString().trim()

            if (username.isEmpty()) {
                Toast.makeText(this, "Please enter a username", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (email.isEmpty()) {
                Toast.makeText(this, "Please enter an email", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // TODO: save to database later
            Toast.makeText(this, "Profile updated successfully!", Toast.LENGTH_SHORT).show()
            finish()
        }

        // Cancel - go back to Profile
        btnCancelEdit.setOnClickListener {
            finish()
        }
    }
}