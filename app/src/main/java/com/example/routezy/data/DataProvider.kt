package com.example.routezy.data

import android.content.Context
import org.json.JSONObject

class DataProvider(private val context: Context) {

    private var _drivers: List<String> = emptyList()
    val drivers: List<String> get() = _drivers

    private var _destinations: List<String> = emptyList()
    val destinations: List<String> get() = _destinations

    fun loadTestData(assetName: String): Boolean {
        try {
            val jsonString = context.assets.open(assetName).bufferedReader().use { it.readText() }
            val jsonObject = JSONObject(jsonString)

            val driversArray = jsonObject.getJSONArray("drivers")
            _drivers = List(driversArray.length()) { driversArray.getString(it) }

            val shipmentsArray = jsonObject.getJSONArray("shipments")
            _destinations = List(shipmentsArray.length()) { shipmentsArray.getString(it) }

            return true
        } catch (e: Exception) {
            e.printStackTrace()
            return false
        }
    }
}
