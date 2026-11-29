package ml.univ.moviefinder.data;

import android.content.Context;

import androidx.lifecycle.LiveData;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import ml.univ.moviefinder.model.Movie;

public class FavoritesStore {

    private final MovieDao movieDao;

    private final ExecutorService executor =
            Executors.newSingleThreadExecutor();

    public FavoritesStore(Context context) {
        movieDao = MovieDatabase.getInstance(context).movieDao();
    }

    public LiveData<List<Movie>> getAllFavorites() {
        return movieDao.getAllFavorites();
    }

    public void add(Movie movie) {
        executor.execute(() -> movieDao.insert(movie));
    }

    public void remove(String imdbId) {
        executor.execute(() -> movieDao.deleteById(imdbId));
    }

    public void toggle(Movie movie) {
        executor.execute(() -> {
            if (movieDao.isFavorite(movie.getImdbId())) {
                movieDao.deleteById(movie.getImdbId());
            } else {
                movieDao.insert(movie);
            }
        });
    }

    public void isFavorite(String imdbId,
                           java.util.function.Consumer<Boolean> callback) {
        executor.execute(() -> {
            boolean result = movieDao.isFavorite(imdbId);

            new android.os.Handler(android.os.Looper.getMainLooper())
                    .post(() -> callback.accept(result));
        });
    }
}