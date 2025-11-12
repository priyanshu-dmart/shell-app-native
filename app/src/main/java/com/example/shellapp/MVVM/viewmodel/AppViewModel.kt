package com.example.shellapp.MVVM.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import com.example.shellapp.MVVM.model.UserApp
import com.example.shellapp.MVVM.repository.AppRepository

// viewmodel/AppViewModel.kt
class AppViewModel(private val repo: AppRepository): ViewModel() {
    val apps: LiveData<List<UserApp>> = repo.getUserApps()
}
