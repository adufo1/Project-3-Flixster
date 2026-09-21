package com.example.flixster

import com.google.gson.annotations.SerializedName

data class Movie(
    @SerializedName("id")
    val id: Int,

    @SerializedName("title")
    val title: String,

    @SerializedName("overview")
    val overview: String,

    @SerializedName("poster_path")
    val posterPath: String?
) {
    // The API only returns a partial path (e.g. "/abc123.jpg"), so we
    // build the full image URL here, once, and use movie.posterUrl everywhere else.
    val posterUrl: String
        get() = "https://image.tmdb.org/t/p/w500$posterPath"
}