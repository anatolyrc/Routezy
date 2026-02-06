package com.example.routezy

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        toolbar.setTitleTextColor(resources.getColor(R.color.white, theme))
        setSupportActionBar(toolbar)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val recyclerView = findViewById<RecyclerView>(R.id.driverRecyclerView)
        val detailsTextView = findViewById<TextView>(R.id.detailsTextView)

        val adapter = DriverAdapter(emptyList()) { driver ->
            viewModel.selectDriver(driver)
        }
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        viewModel.assignments.observe(this) { assignments ->
            adapter.updateData(assignments.keys.toList())
        }

        viewModel.selectedDriver.observe(this) { driver ->
            detailsTextView.text = formatAssignmentDetails(driver)
        }
    }

    private fun formatAssignmentDetails(driver: String?): String {
        return if (driver != null) {
            val destination = viewModel.assignments.value?.get(driver)

            // yes, we're assuming the destination is never null, which it should never be in this case
            // drivers that don't get an assignment should not be in the assignments map
            "Driver: ${driver}\nDestination: ${destination?.address}\nScore: ${destination?.score}"
        } else {
            "Select a driver to see details"
        }
    }
}
