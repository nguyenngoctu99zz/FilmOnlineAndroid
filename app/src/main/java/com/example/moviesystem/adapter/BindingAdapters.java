package com.example.moviesystem.adapter;


import androidx.databinding.BindingAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.example.moviesystem.data.Film;
import java.util.List;

public class BindingAdapters {

    @BindingAdapter(value = {"filmsList", "isOnlineMode"}, requireAll = true)
    public static void setRecyclerViewFilms(RecyclerView recyclerView, List<Film> films, boolean isOnlineMode) {
        if (recyclerView.getAdapter() instanceof FilmAdapter) {
            FilmAdapter adapter = (FilmAdapter) recyclerView.getAdapter();
            if (films != null) {
                adapter.setFilms(films, isOnlineMode);
            }
        }
    }

}
