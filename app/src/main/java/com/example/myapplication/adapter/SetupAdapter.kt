package com.example.myapplication.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.data.SetupItem
import com.example.myapplication.databinding.ItemSetupBinding

class SetupAdapter : ListAdapter<SetupItem, SetupAdapter.SetupViewHolder>(SetupDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SetupViewHolder {
        val binding = ItemSetupBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return SetupViewHolder(binding)
    }

    override fun onBindViewHolder(holder: SetupViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class SetupViewHolder(private val binding: ItemSetupBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(item: SetupItem) {
            binding.apply {
                tvComponentName.text = item.componentName
                tvCategory.text = item.category
                tvPrice.text = "$${item.price}"
                tvPerformance.text = "Rating: ${item.performanceRating}/10"
                ivIcon.setImageResource(item.iconRes)
            }
        }
    }

    class SetupDiffCallback : DiffUtil.ItemCallback<SetupItem>() {
        override fun areItemsTheSame(oldItem: SetupItem, newItem: SetupItem): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: SetupItem, newItem: SetupItem): Boolean {
            return oldItem == newItem
        }
    }
}
