package com.example.flixster

import com.google.gson.annotations.SerializedName

// The now_playing endpoint returns { "results": [ ...movies... ], ... }
// This class just grabs the "results" array and names it something clearer.
data class NowPlayingResponse(
    @SerializedName("results")
    val movies: List<Movie>
)