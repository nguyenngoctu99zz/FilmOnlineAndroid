package com.example.moviesystem.data;

import android.util.Log;
import com.example.moviesystem.data.remote.ApiClient;
import com.example.moviesystem.data.remote.FilmResponse;
import com.example.moviesystem.data.remote.MovieApi;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import retrofit2.Response;

public class FilmRepository {

    private final FilmDao filmDao;
    private final MovieApi tmdbApi;

    public FilmRepository(android.app.Application application) {
        FilmDatabase db = FilmDatabase.getInstance(application);
        filmDao = db.filmDao();
        tmdbApi = ApiClient.getApi();
    }

    // --- Online (synchronous) ---
    public List<Film> getPopularFilmsOnline() {
        try {
            Response<FilmResponse> response = tmdbApi.getPopularFilms(ApiClient.API_KEY).execute();
            if (response.isSuccessful() && response.body() != null) {
                return response.body().getResults();
            }
        } catch (IOException e) {
            Log.e("FilmRepository", "Online fetch error", e);
        }
        return Collections.emptyList();
    }

    public List<Film> searchFilmsOnline(String query) {
        try {
            Response<FilmResponse> response = tmdbApi.searchFilms(ApiClient.API_KEY, query).execute();
            if (response.isSuccessful() && response.body() != null) {
                return response.body().getResults();
            }
        } catch (IOException e) {
            Log.e("FilmRepository", "Online search error", e);
        }
        return Collections.emptyList();
    }

    // --- Local ---
    public List<Film> getAllFilmsLocal() {
        return filmDao.getAll();
    }

    public List<Film> searchFilmsLocal(String query) {
        return filmDao.search("%" + query + "%");
    }

    public void saveFilm(Film film) {
        filmDao.insertAll(Collections.singletonList(film));
    }

    public void deleteFilm(Film film) {
        filmDao.delete(film);
    }
}