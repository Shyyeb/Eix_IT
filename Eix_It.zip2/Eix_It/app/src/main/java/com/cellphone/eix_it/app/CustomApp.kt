package com.cellphone.eix_it.app

import android.app.Application
import android.util.Log
import com.cellphone.eix_it.data.User

class CustomApp : Application() {


    private val user = User("test", "1111")

    override fun onCreate() {
        super.onCreate()

        Log.e("Custom App", "onCreate is called")
    }

    fun getUser() = this.user
}