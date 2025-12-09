package com.example.coffee.activities

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge // Tương đương EdgeToEdge.enable(this)
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.Observer
import androidx.recyclerview.widget.GridLayoutManager
import com.bumptech.glide.Glide
import com.example.coffee.adapters.ItemListCategoryAdapter
import com.example.coffee.adapters.PopularAdapter
import com.example.coffee.databinding.ActivityItemsListBinding // Giả định bạn sử dụng View Binding
import com.example.coffee.viewmodel.MainViewModel

class ItemsListActivity : AppCompatActivity() {

    private lateinit var binding: ActivityItemsListBinding
    private val viewModel = MainViewModel()
    private var id: String = ""
    private var title: String = ""
    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityItemsListBinding.inflate(layoutInflater)
        setContentView(binding.root)

        getBundles()
        initList()
        }

    private fun initList() {
        binding.apply {
            progressBar.visibility = View.VISIBLE
            viewModel.loadItems(id).observe(this@ItemsListActivity,
                Observer{
                    listView.layoutManager = GridLayoutManager(this@ItemsListActivity,2)
                    listView.adapter = ItemListCategoryAdapter(it)
                    progressBar.visibility = View.GONE
                })
            backBtn.setOnClickListener { finish() }
        }
    }

    private fun getBundles() {
        id =intent.getStringExtra("id")?:""
        title=intent.getStringExtra("title")?:""

        binding.catagoryTxt.text=title

    }

}
