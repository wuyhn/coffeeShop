package com.example.coffee.activities

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.coffee.databinding.ActivityDetailBinding // Giả định View Binding được bật

class DetailActivity : AppCompatActivity() {

    // Khai báo View Binding ở cấp Class
    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Bật chế độ Edge-to-Edge (Tương đương EdgeToEdge.enable(this))
        enableEdgeToEdge()

        // Khởi tạo View Binding và thiết lập Content View
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Thiết lập Window Insets (Tương đương với logic ViewCompat trong Java)
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            // Áp dụng padding cho View gốc (root View)
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets // Trả về đối tượng insets đã sửa đổi
        }
    }
}