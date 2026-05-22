package com.cellphone.eix_it.screens.profile

class ProfilePresenter : ProfileContract.Presenter {

    private var view: ProfileContract.View? = null

    override fun attach(view: ProfileContract.View) {
        this.view = view
    }

    override fun onBackClicked() {
        view?.navigateBack()
    }

    override fun onLogoutClicked() {
        // Here you could clear user sessions if needed
        view?.navigateToLogin()
    }
}