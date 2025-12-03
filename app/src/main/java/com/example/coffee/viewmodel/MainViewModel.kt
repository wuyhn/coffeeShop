package com.example.coffee.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import com.example.coffee.Repository.MainRepository
import com.example.coffee.domain.BannerModel

class MainViewModel: ViewModel() {
    private val repository = MainRepository()
    fun loadBanner(): LiveData<MutableList<BannerModel>>{
        return repository.loadBanner()
    }
}