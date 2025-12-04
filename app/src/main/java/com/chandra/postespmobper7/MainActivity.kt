package com.chandra.postespmobper7

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.chandra.postespmobper7.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Ubah Judul ActionBar Utama sesuai screenshot
        supportActionBar?.title = "Harry Potter Books"

        setupRecyclerView()
    }

    private fun setupRecyclerView() {
        val books = getSampleBooks()
        val adapter = BookAdapter(books) { book ->
            val intent = Intent(this, BookDetailActivity::class.java)
            intent.putExtra("BOOK_DATA", book)
            startActivity(intent)
        }

        binding.rvBooks.layoutManager = LinearLayoutManager(this)
        binding.rvBooks.adapter = adapter
    }

    private fun getSampleBooks(): List<Book> {
        // GANTI gambar ini dengan gambar cover Harry Potter yang kamu miliki di folder drawable
        val dummyImg = R.drawable.ic_launcher_foreground

        return listOf(
            Book(
                title = "Harry Potter and the Sorcerer's Stone",
                date = "Jun 26, 1997",
                description = "On his birthday, Harry Potter discovers that he is the son of two well-known wizards, from whom he has inherited magical powers. He must attend a famous school of magic and sorcery, where he establishes a friendship with two young men who will become his companions on his adventure. During his first year at Hogwarts, he discovers that a malevolent and powerful wizard named Voldemort is in search of a philosopher's stone that prolongs the life of its owner.",
                photo = R.drawable.foto1,
                quote = "\"...this is a terrific book.\" The Sunday Telegraph",
                pages = "Pages: 223"
            ),
            Book(
                title = "Harry Potter and the Chamber of Secrets",
                date = "Jul 2, 1998",
                description = "Harry's second year at Hogwarts begins with a warning from Dobby, a house-elf. Students are found petrified, and Harry must uncover the mystery of the Chamber of Secrets before the school is forced to close.",
                photo = R.drawable.foto2,
                quote = "\"...a fast-paced thriller.\" The Guardian",
                pages = "Pages: 251"
            ),
            Book(
                title = "Harry Potter and the Prisoner of Azkaban",
                date = "Jul 8, 1999",
                description = "Harry learns that Sirius Black, a dangerous wizard, has escaped from Azkaban prison and is believed to be after him. As he investigates, he uncovers dark secrets about his parents' past.",
                photo = R.drawable.foto3,
                quote = "\"...darker and more complex.\" The Times",
                pages = "Pages: 317"
            ),
            Book(
                title = "Harry Potter and the Goblet of Fire",
                date = "Jul 8, 2000",
                description = "The Triwizard Tournament comes to Hogwarts, and Harry is mysteriously selected as a champion. He faces dangerous tasks, dragons, and the return of Lord Voldemort in physical form.",
                photo = R.drawable.foto4,
                quote = "\"...spellbinding.\" The New York Times",
                pages = "Pages: 636"
            ),
            Book(
                title = "Harry Potter and the Order of the Phoenix",
                date = "Jun 21, 2003",
                description = "Harry forms Dumbledore's Army to teach defensive magic to his peers. He faces persecution from the Ministry of Magic and learns about the prophecy concerning him and Voldemort.",
                photo = R.drawable.foto5,
                quote = "\"...rich and satisfying.\" USA Today",
                pages = "Pages: 766"
            )
        )
    }
}