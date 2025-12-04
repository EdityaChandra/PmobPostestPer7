package com.chandra.postespmobper7

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.chandra.postespmobper7.databinding.ItemBookBinding

class BookAdapter(
    private val listBook: List<Book>,
    private val onItemClick: (Book) -> Unit
) : RecyclerView.Adapter<BookAdapter.ViewHolder>() {

    class ViewHolder(val binding: ItemBookBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemBookBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val book = listBook[position]
        with(holder.binding) {
            tvTitle.text = book.title
            tvDate.text = book.date
            imgPhoto.setImageResource(book.photo)

            // Klik item
            root.setOnClickListener { onItemClick(book) }
        }
    }

    override fun getItemCount(): Int = listBook.size
}