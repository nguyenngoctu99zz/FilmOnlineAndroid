package com.example.moviesystem;


import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.moviesystem.adapter.FilmAdapter;
import com.example.moviesystem.data.Film;
import com.example.moviesystem.databinding.ActivityMainBinding;
import com.example.moviesystem.viewmodel.FilmViewModel;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private FilmViewModel viewModel;
    private FilmAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = DataBindingUtil.setContentView(this, R.layout.activity_main);
        viewModel = new FilmViewModel(getApplication());
        binding.setFilmViewModel(viewModel);

        setupRecyclerView();
    }

    private void setupRecyclerView() {
        adapter = new FilmAdapter(new FilmAdapter.OnFilmInteractionListener() {
            @Override
            public void onFilmClick(Film film) {
                Intent intent = new Intent(MainActivity.this, FilmDetailActivity.class);
                intent.putExtra("FILM_TITLE", film.getTitle());
                intent.putExtra("FILM_OVERVIEW", film.getOverview());
                intent.putExtra("FILM_POSTER", film.getPosterPath());
                intent.putExtra("FILM_DATE", film.getReleaseDate());
                startActivity(intent);
            }

            @Override
            public void onSaveClick(Film film) {
                viewModel.saveToOffline(film);
            }

            @Override
            public void onDeleteClick(Film film) {
                viewModel.deleteFromOffline(film);
            }
        });
        binding.recyclerView.setLayoutManager(new LinearLayoutManager(this));
        binding.recyclerView.setAdapter(adapter);
    }
}