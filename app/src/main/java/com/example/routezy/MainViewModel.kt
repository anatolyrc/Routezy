package com.example.routezy

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.routezy.data.DataProvider
import com.example.routezy.routing.Destination
import com.example.routezy.routing.TopSecretRoutingAlgorithm
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainViewModel(application: Application) : AndroidViewModel(application) {

    private val _assignments = MutableLiveData<Map<String, Destination>>()
    val assignments: LiveData<Map<String, Destination>> = _assignments

    private val _selectedDriver = MutableLiveData<String?>()
    val selectedDriver: LiveData<String?> = _selectedDriver

    init {
        loadData()
    }

    private fun loadData() {
        viewModelScope.launch {
            val result = withContext(Dispatchers.Default) {
                val dataProvider = DataProvider(getApplication())
                dataProvider.loadTestData("test_data.json")
                TopSecretRoutingAlgorithm.calculateAssignments(dataProvider.drivers, dataProvider.destinations)
            }
            _assignments.value = result
        }
    }

    fun selectDriver(driver: String) {
        _selectedDriver.value = driver
    }
}
