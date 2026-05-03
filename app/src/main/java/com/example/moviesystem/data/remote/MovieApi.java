package com.example.moviesystem.data.remote;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface MovieApi {

    @GET("movie/popular")
    Call<FilmResponse> getPopularFilms(@Query("api_key") String apiKey);

    @GET("search/movie")
    Call<FilmResponse> searchFilms(@Query("api_key") String apiKey,
                                   @Query("query") String query);
}