package com.example.moviesystem;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.bumptech.glide.Glide;
import com.example.moviesystem.databinding.ActivityFilmDetailBinding;
import com.example.moviesystem.data.remote.ApiClient;
import com.example.moviesystem.viewmodel.FilmDetailViewModel;

public class FilmDetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityFilmDetailBinding binding = ActivityFilmDetailBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        String title = getIntent().getStringExtra("FILM_TITLE");
        String overview = getIntent().getStringExtra("FILM_OVERVIEW");
        String posterPath = getIntent().getStringExtra("FILM_POSTER");
        String date = getIntent().getStringExtra("FILM_DATE");

        FilmDetailViewModel viewModel = new FilmDetailViewModel(title, date, overview, posterPath);
        binding.setDetailViewModel(viewModel);

        if (posterPath != null) {
            Glide.with(this)
                    .load(ApiClient.IMAGE_BASE_URL + posterPath)
                    .centerCrop()
                    .into(binding.detailPoster);
        }
    }
}