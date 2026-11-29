package ml.univ.moviefinder.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import java.util.ArrayList;
import java.util.List;

import ml.univ.moviefinder.data.MovieRepository;
import ml.univ.moviefinder.model.Movie;

public class MoviesViewModel extends ViewModel {

    private final MutableLiveData<List<Movie>> movies =
            new MutableLiveData<>(new ArrayList<>());

    private final MutableLiveData<Boolean> loading =
            new MutableLiveData<>(false);

    private final MutableLiveData<String> error =
            new MutableLiveData<>();

    private final MovieRepository repository = new MovieRepository();

    public LiveData<List<Movie>> getMovies() {
        return movies;
    }

    public LiveData<Boolean> getLoading() {
        return loading;
    }

    public LiveData<String> getError() {
        return error;
    }

    public void search(String query) {
        String cleanQuery = query.trim();

        if (cleanQuery.isEmpty()) {
            movies.setValue(new ArrayList<>());
            error.setValue(null);
            loading.setValue(false);
            return;
        }

        loading.setValue(true);
        error.setValue(null);

        repository.searchMovies(cleanQuery, 1,
                new MovieRepository.SearchCallback() {

                    @Override
                    public void onSuccess(
                            ml.univ.moviefinder.model.SearchResponse result) {

                        movies.setValue(
                                result.results != null
                                        ? result.results
                                        : new ArrayList<>()
                        );

                        loading.setValue(false);
                    }

                    @Override
                    public void onError(String message) {
                        movies.setValue(new ArrayList<>());
                        error.setValue(message);
                        loading.setValue(false);
                    }
                });
    }
}