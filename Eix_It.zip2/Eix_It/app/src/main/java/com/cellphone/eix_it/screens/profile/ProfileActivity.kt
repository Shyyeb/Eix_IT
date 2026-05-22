package com.cellphone.eix_it.screens.profile

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.cellphone.eix_it.R
import com.cellphone.eix_it.screens.editprofile.EditProfileActivity
import com.cellphone.eix_it.screens.login.LoginActivity
import com.cellphone.eix_it.utils.showToast
import com.cellphone.eix_it.screens.notifications.NotificationsActivity

class ProfileActivity : AppCompatActivity(), ProfileContract.View {

    private val presenter = ProfilePresenter()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        presenter.attach(this)

        findViewById<Button>(R.id.btnBackToDashboard).setOnClickListener {
            presenter.onBackClicked()
        }

        findViewById<Button>(R.id.btnLogout).setOnClickListener {
            presenter.onLogoutClicked()
        }

        // Navigate to Edit Profile
        findViewById<Button>(R.id.btnEditProfile).setOnClickListener {
            startActivity(Intent(this, EditProfileActivity::class.java))
        }

        // Notifications placeholder
        findViewById<Button>(R.id.btnNotifications).setOnClickListener {
            startActivity(Intent(this, NotificationsActivity::class.java))
        }
    }

    override fun navigateBack() {
        finish()
    }

    override fun navigateToLogin() {
        showToast("Logged out successfully")
        val intent = Intent(this, LoginActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
    }

    override fun showProfileData(name: String, email: String) {

    }
}