package com.example.routezy

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class DriverAdapter(
    private var drivers: List<String>,
    private val onDriverSelected: (String) -> Unit
) : RecyclerView.Adapter<DriverAdapter.ViewHolder>() {
    private var selectedIndex = RecyclerView.NO_POSITION

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val textView: TextView = view.findViewById(R.id.text)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.driver_list_item, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val driver = drivers[position]
        holder.textView.text = driver
        holder.itemView.isSelected = selectedIndex == position

        holder.itemView.setOnClickListener {
            if (selectedIndex != RecyclerView.NO_POSITION) {
                notifyItemChanged(selectedIndex)
            }
            selectedIndex = position
            notifyItemChanged(position)

            onDriverSelected(driver)
        }
    }

    override fun getItemCount() = drivers.size

    fun updateData(newDrivers: List<String>) {
        drivers = newDrivers
        notifyDataSetChanged()
    }
}
