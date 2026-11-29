package ml.univ.moviefinder.data;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import java.util.List;

import ml.univ.moviefinder.model.Movie;

@Dao
public interface MovieDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(Movie movie);

    @Query("DELETE FROM favorites WHERE imdbId = :imdbId")
    void deleteById(String imdbId);

    @Query("SELECT * FROM favorites ORDER BY title ASC")
    LiveData<List<Movie>> getAllFavorites();

    @Query("SELECT EXISTS(SELECT 1 FROM favorites WHERE imdbId = :imdbId)")
    boolean isFavorite(String imdbId);
}