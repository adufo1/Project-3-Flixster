package com.example.flixster

import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Query

interface MovieApi {

    @GET("movie/now_playing")
    fun getNowPlaying(
        @Query("api_key") apiKey: String
    ): Call<NowPlayingResponse>

    companion object {
        const val BASE_URL = "https://api.themoviedb.org/3/"
       
        const val API_KEY = "a07e22bc18f5cb106bfe4cc1f83ad8ed"
    }
}
