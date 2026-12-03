package ml.univ.moviefinder.data;

import ml.univ.moviefinder.BuildConfig;
import ml.univ.moviefinder.model.Movie;
import ml.univ.moviefinder.model.SearchResponse;
import ml.univ.moviefinder.network.ApiClient;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MovieRepository {

    public interface SearchCallback {
        void onSuccess(SearchResponse result);
        void onError(String message);
    }

    public interface DetailCallback {
        void onSuccess(Movie movie);
        void onError(String message);
    }

    public void searchMovies(String query, int page, SearchCallback callback) {

        ApiClient.get()
                .search(BuildConfig.OMDB_API_KEY, query, page)
                .enqueue(new Callback<SearchResponse>() {

                    @Override
                    public void onResponse(
                            Call<SearchResponse> call,
                            Response<SearchResponse> response) {

                        if (!response.isSuccessful()) {
                            callback.onError(httpErrorMessage(response.code()));
                            return;
                        }

                        SearchResponse result = response.body();

                        if (result == null) {
                            callback.onError("Réponse vide du serveur.");
                            return;
                        }

                        if ("True".equalsIgnoreCase(result.response)) {
                            callback.onSuccess(result);
                        } else {
                            callback.onError(
                                    result.error != null
                                            ? result.error
                                            : "Aucun résultat trouvé."
                            );
                        }
                    }

                    @Override
                    public void onFailure(
                            Call<SearchResponse> call,
                            Throwable t) {

                        callback.onError(
                                "Erreur réseau : " + t.getMessage()
                        );
                    }
                });
    }

    public void getMovieDetails(String imdbId, DetailCallback callback) {

        ApiClient.get()
                .detail(BuildConfig.OMDB_API_KEY, imdbId, "full")
                .enqueue(new Callback<Movie>() {

                    @Override
                    public void onResponse(
                            Call<Movie> call,
                            Response<Movie> response) {

                        if (!response.isSuccessful()) {
                            callback.onError(httpErrorMessage(response.code()));
                            return;
                        }

                        Movie movie = response.body();

                        if (movie == null || movie.getTitle() == null) {
                            callback.onError(
                                    "Impossible de récupérer les détails du film."
                            );
                            return;
                        }

                        callback.onSuccess(movie);
                    }

                    @Override
                    public void onFailure(
                            Call<Movie> call,
                            Throwable t) {

                        callback.onError(
                                "Erreur réseau : " + t.getMessage()
                        );
                    }
                });
    }

    private String httpErrorMessage(int code) {
        if (code == 401) {
            return "Clé API invalide ou non autorisée. Vérifie ta clé OMDb.";
        }

        return "Erreur HTTP : " + code;
    }
}