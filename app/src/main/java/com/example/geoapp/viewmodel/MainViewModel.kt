package com.example.geoapp.viewmodel

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.geoapp.model.Landmark
import com.example.geoapp.network.RetrofitClient
import kotlinx.coroutines.launch

class MainViewModel : ViewModel() {

    private val _landmarks = MutableLiveData<List<Landmark>>()
    val landmarks: LiveData<List<Landmark>> get() = _landmarks

    fun fetchLandmarks() {
        viewModelScope.launch {
            try {
                val data = RetrofitClient.api.getLandmarks(key = "24141204")
                _landmarks.value = data
                data.forEach {
                    Log.d("API_DATA", "Title: ${it.title}, Score: ${it.score}")
                }

            } catch (e: Exception) {
                Log.e("API_ERROR", e.message ?: "Unknown error")
            }
        }
    }
}
