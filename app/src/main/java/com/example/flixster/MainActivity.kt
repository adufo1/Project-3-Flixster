package com.example.flixster

import android.content.res.Configuration
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import com.example.flixster.databinding.ActivityMainBinding
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        title = "Flixster: Now Playing"

        // Stretch goal (orientation responsivity): 1 column in portrait, 2 in landscape.
        val spanCount = if (resources.configuration.orientation ==
            Configuration.ORIENTATION_LANDSCAPE
        ) 2 else 1
        binding.rvMovies.layoutManager = GridLayoutManager(this, spanCount)

        fetchNowPlayingMovies()
    }

    private fun fetchNowPlayingMovies() {
        val retrofit = Retrofit.Builder()
            .baseUrl(MovieApi.BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        val api = retrofit.create(MovieApi::class.java)

        api.getNowPlaying(MovieApi.API_KEY).enqueue(object : Callback<NowPlayingResponse> {
            override fun onResponse(
                call: Call<NowPlayingResponse>,
                response: Response<NowPlayingResponse>
            ) {
                if (response.isSuccessful) {
                    val movies = response.body()?.movies ?: emptyList()
                    binding.rvMovies.adapter = MovieAdapter(movies)
                } else {
                    Log.e("MainActivity", "Bad response: ${response.code()}")
                    Toast.makeText(
                        this@MainActivity,
                        "Couldn't load movies (${response.code()})",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }

            override fun onFailure(call: Call<NowPlayingResponse>, t: Throwable) {
                Log.e("MainActivity", "Network request failed", t)
                Toast.makeText(
                    this@MainActivity,
                    "Network error: ${t.message}",
                    Toast.LENGTH_SHORT
                ).show()
            }
        })
    }
}