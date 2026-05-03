package com.example.moviesystem.viewmodel;

import android.app.Application;
import android.os.Handler;
import android.os.Looper;
import androidx.databinding.BaseObservable;
import androidx.databinding.Bindable;
import com.example.moviesystem.BR;
import com.example.moviesystem.data.Film;
import com.example.moviesystem.data.FilmRepository;
import java.util.List;

public class FilmViewModel extends BaseObservable {

    private final FilmRepository repository;
    private String searchQuery = "";
    private boolean localOnly = false;
    private List<Film> films;

    public FilmViewModel(Application application) {
        repository = new FilmRepository(application);
        performSearch();
    }

    @Bindable
    public String getSearchQuery() {
        return searchQuery;
    }

    public void setSearchQuery(String query) {
        if (this.searchQuery != null && this.searchQuery.equals(query)) return;
        this.searchQuery = query;
        notifyPropertyChanged(BR.searchQuery);
        performSearch();
    }

    @Bindable
    public boolean isLocalOnly() {
        return localOnly;
    }

    public void setLocalOnly(boolean localOnly) {
        if (this.localOnly == localOnly) return;
        this.localOnly = localOnly;
        notifyPropertyChanged(BR.localOnly);
        performSearch();
    }

    @Bindable
    public List<Film> getFilms() {
        return films;
    }

    public void setFilms(List<Film> films) {
        this.films = films;
        notifyPropertyChanged(BR.films);
    }

    private void performSearch() {
        new Thread(() -> {
            List<Film> result;
            if (localOnly) {
                if (searchQuery.isEmpty()) {
                    result = repository.getAllFilmsLocal();
                } else {
                    result = repository.searchFilmsLocal(searchQuery);
                }
            } else {
                if (searchQuery.isEmpty()) {
                    result = repository.getPopularFilmsOnline();
                } else {
                    result = repository.searchFilmsOnline(searchQuery);
                }
            }
            new Handler(Looper.getMainLooper()).post(() -> setFilms(result));
        }).start();
    }

    public void saveToOffline(Film film) {
        new Thread(() -> repository.saveFilm(film)).start();
    }

    public void deleteFromOffline(Film film) {
        new Thread(() -> {
            repository.deleteFilm(film);
            if (localOnly) {
                performSearch();
            }
        }).start();
    }
}