package com.example.coffee.activities

import android.view.View
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.bumptech.glide.Glide
import com.example.coffee.R
import com.example.coffee.adapters.CategoryAdapter
import com.example.coffee.adapters.PopularAdapter
import com.example.coffee.databinding.ActivityMainBinding
import com.example.coffee.viewmodel.MainViewModel

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private val viewModel: MainViewModel by viewModels()
        override fun onCreate(savedInstanceState: Bundle?) {

            super.onCreate(savedInstanceState)
            enableEdgeToEdge()

            binding = ActivityMainBinding.inflate(layoutInflater)
            setContentView(binding.root)

            ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
                val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
                insets
            }
            initBanner()
            initCategory()
            initPopular()
        }

    private fun initPopular() {
        binding.apply {
            progressBarCategory.visibility = View.VISIBLE
            viewModel.loadPopular().observeForever {
                popularView.layoutManager = LinearLayoutManager(this@MainActivity,
                    LinearLayoutManager.HORIZONTAL, false)
                popularView.adapter = PopularAdapter(it)
                progressBarPopular.visibility =View.GONE
            }
            viewModel.loadPopular()
        }
    }

    private fun initCategory() {
        binding.apply {
            progressBarCategory.visibility = View.VISIBLE
            viewModel.loadCategory().observeForever {
                categoryView.adapter = CategoryAdapter(it)
                categoryView.layoutManager =
                    LinearLayoutManager(this@MainActivity,
                        LinearLayoutManager.HORIZONTAL,false)
                progressBarCategory.visibility = View.GONE
            }
            viewModel.loadCategory()
        }
    }

    private fun initBanner() {
        binding.apply{
            progressBarBanner.visibility= View.VISIBLE
            viewModel.loadBanner().observeForever{
                Glide.with(this@MainActivity)
                    .load(it[0].url)
                    .into(banner)
                progressBarBanner.visibility = View.GONE
            }
//            ViewModel.loadBanner()
        }
    }
}