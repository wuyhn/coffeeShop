package com.example.coffee.activities

import android.os.Bundle
import androidx.activity.enableEdgeToEdge // Tương đương EdgeToEdge.enable(this)
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.coffee.databinding.ActivityItemsListBinding // Giả định bạn sử dụng View Binding

class ItemsListActivity : AppCompatActivity() {

    private lateinit var binding: ActivityItemsListBinding

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityItemsListBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
                val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

    }
}