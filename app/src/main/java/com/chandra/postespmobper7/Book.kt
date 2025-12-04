package com.chandra.postespmobper7

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Book(
    val title: String,
    val date: String,
    val description: String,
    val photo: Int,
    val quote: String, // Tambahan untuk kutipan di bawah gambar
    val pages: String  // Tambahan untuk jumlah halaman
) : Parcelable