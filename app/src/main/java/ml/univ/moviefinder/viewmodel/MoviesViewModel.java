package ml.univ.moviefinder.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import ml.univ.moviefinder.model.FakeData;
import ml.univ.moviefinder.model.Movie;

public class MoviesViewModel extends ViewModel {

    private final List<Movie> allMovies = FakeData.getMovies();

    private final MutableLiveData<List<Movie>> movies =
            new MutableLiveData<>(new ArrayList<>(allMovies));

    public LiveData<List<Movie>> getMovies() {
        return movies;
    }

    public void search(String query) {
        String q = query.trim().toLowerCase(Locale.ROOT);

        if (q.isEmpty()) {
            movies.setValue(new ArrayList<>(allMovies));
            return;
        }

        List<Movie> result = new ArrayList<>();

        for (Movie movie : allMovies) {
            if (movie.getTitle().toLowerCase(Locale.ROOT).contains(q)) {
                result.add(movie);
            }
        }

        movies.setValue(result);
    }
}