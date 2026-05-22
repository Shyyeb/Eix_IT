package com.cellphone.eix_it.screens.profile

interface ProfileContract {
    interface View {
        fun navigateBack()
        fun navigateToLogin() // Added this
        fun showProfileData(name: String, email: String)
    }

    interface Presenter {
        fun attach(view: View)
        fun onBackClicked()
        fun onLogoutClicked() // Added this
    }
}