package com.chandra.postespmobper7

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.chandra.postespmobper7.databinding.ActivityBookDetailBinding

class BookDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityBookDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityBookDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Ubah Judul ActionBar sesuai screenshot
        supportActionBar?.title = "Book Detail"
        // Tampilkan tombol back
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        // Ambil data dari Intent
        val book = intent.getParcelableExtra<Book>("BOOK_DATA")

        book?.let {
            binding.imgDetailPhoto.setImageResource(it.photo)
            binding.tvDetailQuote.text = it.quote
            binding.tvDetailTitle.text = it.title
            // Di detail Activity, judul juga ditampilkan ulang di bawah gambar
            binding.tvDetailDate.text = it.date
            binding.tvDetailDesc.text = it.description
            binding.tvDetailPages.text = it.pages
        }
    }

    // Agar tombol back di pojok kiri atas berfungsi
    override fun onSupportNavigateUp(): Boolean {
        onBackPressed()
        return true
    }
}