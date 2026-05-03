package com.example.moviesystem.data.remote;

import com.example.moviesystem.data.Film;
import com.google.gson.annotations.SerializedName;
import java.util.List;

public class FilmResponse {

    @SerializedName("page")
    private int page;

    @SerializedName("results")
    private List<Film> results;

    public int getPage() { return page; }
    public void setPage(int page) { this.page = page; }

    public List<Film> getResults() { return results; }
    public void setResults(List<Film> results) { this.results = results; }
}