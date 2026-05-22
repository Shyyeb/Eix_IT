package com.cellphone.eix_it.screens.login

import com.cellphone.eix_it.app.CustomApp

class LoginModel(private val app: CustomApp) {


    fun isValidCredentials(username: String, password: String): Boolean {

        val user = app.getUser()


        return user.username.equals(username, ignoreCase = false)
                && user.password.equals(password, ignoreCase = false)
    }
}