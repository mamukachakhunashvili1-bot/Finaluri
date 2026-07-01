package com.example.myapplication

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.myapplication.data.SetupItem
import com.example.myapplication.databinding.ActivityAddComponentBinding
import com.example.myapplication.viewmodel.SetupViewModel
import com.example.myapplication.viewmodel.SetupViewModelFactory

class AddComponentActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddComponentBinding
    private val viewModel: SetupViewModel by viewModels {
        SetupViewModelFactory((application as NexusApplication).repository)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddComponentBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupCategoryDropdown()

        binding.btnSave.setOnClickListener {
            saveItem()
        }
    }

    private fun setupCategoryDropdown() {
        val categories = arrayOf("CPU", "GPU", "RAM", "Case", "Motherboard", "PSU", "Storage")
        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, categories)
        binding.actvCategory.setAdapter(adapter)
    }

    private fun saveItem() {
        val name = binding.etName.text.toString()
        val category = binding.actvCategory.text.toString()
        val price = binding.etPrice.text.toString().toDoubleOrNull()
        val rating = binding.etRating.text.toString().toIntOrNull()

        if (name.isBlank() || category.isBlank() || price == null || rating == null) {
            Toast.makeText(this, "Please fill all fields correctly", Toast.LENGTH_SHORT).show()
            return
        }

        val item = SetupItem(
            componentName = name,
            category = category,
            price = price,
            performanceRating = rating,
            iconRes = R.drawable.ic_launcher_foreground // Default icon for simplicity
        )

        viewModel.insert(item)
        finish()
    }
}
