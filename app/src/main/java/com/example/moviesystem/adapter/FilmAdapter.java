package com.example.moviesystem.adapter;


import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.example.moviesystem.databinding.ItemFilmBinding;
import com.example.moviesystem.data.Film;
import com.example.moviesystem.data.remote.ApiClient;
import java.util.ArrayList;
import java.util.List;

public class FilmAdapter extends RecyclerView.Adapter<FilmAdapter.FilmViewHolder> {

    private List<Film> films = new ArrayList<>();
    private final OnFilmInteractionListener listener;
    private boolean isOnlineMode = false;

    public interface OnFilmInteractionListener {
        void onFilmClick(Film film);
        void onSaveClick(Film film);
        void onDeleteClick(Film film);
    }

    public FilmAdapter(OnFilmInteractionListener listener) {
        this.listener = listener;
    }

    public void setFilms(List<Film> films, boolean online) {
        this.films = films != null ? films : new ArrayList<>();
        this.isOnlineMode = online;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public FilmViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemFilmBinding binding = ItemFilmBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
        return new FilmViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull FilmViewHolder holder, int position) {
        Film film = films.get(position);
        holder.bind(film, listener, isOnlineMode);
    }

    @Override
    public int getItemCount() {
        return films.size();
    }

    static class FilmViewHolder extends RecyclerView.ViewHolder {
        private final ItemFilmBinding binding;

        public FilmViewHolder(ItemFilmBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        public void bind(Film film, OnFilmInteractionListener listener, boolean isOnlineMode) {
            binding.setFilm(film);
            binding.executePendingBindings();

            // Load poster
            Glide.with(itemView.getContext())
                    .load(ApiClient.IMAGE_BASE_URL + film.getPosterPath())
                    .centerCrop()
                    .into(binding.filmPoster);

            // Buttons based on mode
            if (isOnlineMode) {
                binding.btnSaveOffline.setVisibility(android.view.View.VISIBLE);
                binding.btnDeleteOffline.setVisibility(android.view.View.GONE);
                binding.btnSaveOffline.setOnClickListener(v -> listener.onSaveClick(film));
            } else {
                binding.btnSaveOffline.setVisibility(android.view.View.GONE);
                binding.btnDeleteOffline.setVisibility(android.view.View.VISIBLE);
                binding.btnDeleteOffline.setOnClickListener(v -> listener.onDeleteClick(film));
            }

            itemView.setOnClickListener(v -> listener.onFilmClick(film));
        }
    }
}
