package com.example.moviesystem.data;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

@Database(entities = {Film.class}, version = 2, exportSchema = false)
public abstract class FilmDatabase extends RoomDatabase {

    private static volatile FilmDatabase instance;

    public abstract FilmDao filmDao();

    public static FilmDatabase getInstance(final Context context) {
        if (instance == null) {
            synchronized (FilmDatabase.class) {
                if (instance == null) {
                    instance = Room.databaseBuilder(context.getApplicationContext(),
                                    FilmDatabase.class, "film_database")
                            .fallbackToDestructiveMigration()
                            .build();
                }
            }
        }
        return instance;
    }
}