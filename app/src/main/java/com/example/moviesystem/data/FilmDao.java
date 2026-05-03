package com.example.moviesystem.data;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import java.util.List;

@Dao
public interface FilmDao {

    @Query("SELECT * FROM films")
    List<Film> getAll();

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertAll(List<Film> films);

    @Delete
    void delete(Film film);

    @Query("DELETE FROM films")
    void deleteAll();

    @Query("SELECT * FROM films WHERE title LIKE :query")
    List<Film> search(String query);
}
