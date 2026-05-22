package com.cellphone.eix_it.screens.login

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.cellphone.eix_it.R
import com.cellphone.eix_it.app.CustomApp
import com.cellphone.eix_it.screens.dashboard.DashboardActivity
import com.cellphone.eix_it.screens.forgotpassword.ForgotPasswordActivity

class LoginActivity : AppCompatActivity(), LoginContract.View {

    private lateinit var presenter: LoginPresenter

    private lateinit var etUsername: EditText
    private lateinit var etPassword: EditText
    private lateinit var btnLogin: Button
    private lateinit var tvCreateAccount: TextView
    private lateinit var tvForgotPassword: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_login)

        val root = findViewById<android.view.View>(android.R.id.content)
        ViewCompat.setOnApplyWindowInsetsListener(root) { v, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom)
            insets
        }

        etUsername = findViewById(R.id.etUsername)
        etPassword = findViewById(R.id.etPassword)
        btnLogin = findViewById(R.id.btnLogin)
        tvCreateAccount = findViewById(R.id.tvCreateAccount)
        tvForgotPassword = findViewById(R.id.tvForgotPassword)

        val app = application as CustomApp
        val model = LoginModel(app)
        presenter = LoginPresenter(this, model)

        btnLogin.setOnClickListener {
            val username = getEditTextValue(R.id.etUsername)
            val password = getEditTextValue(R.id.etPassword)
            presenter.validateCredentials(username, password)
        }

        tvCreateAccount.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }

        // Navigate to Forgot Password
        tvForgotPassword.setOnClickListener {
            startActivity(Intent(this, ForgotPasswordActivity::class.java))
        }
    }

    override fun showEmptyMessage() {
        toast("Fields cannot be empty!")
    }

    override fun showSuccessMessage() {
        toast("Login successful!")
    }

    override fun showDashboardScreen() {
        startActivity(Intent(this, DashboardActivity::class.java))
        finish()
    }

    override fun showInvalidCredentials() {
        toast("Invalid credentials")
    }

    override fun getEditTextValue(viewId: Int): String {
        val editText = findViewById<EditText>(viewId)
        return editText.text.toString().trim()
    }

    override fun toast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}