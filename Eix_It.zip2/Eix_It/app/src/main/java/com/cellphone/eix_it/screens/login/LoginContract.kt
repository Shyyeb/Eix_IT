package com.cellphone.eix_it.screens.login

class LoginContract {
    interface View {
        fun showEmptyMessage()
        fun showSuccessMessage()
        fun showDashboardScreen()
        fun showInvalidCredentials()
        abstract fun getEditTextValue(etUsername: Int): String
        abstract fun toast(s: String)
    }

    interface Presenter {
        fun validateCredentials(username: String, password: String)
    }
}