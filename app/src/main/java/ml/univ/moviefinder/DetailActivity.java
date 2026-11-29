package ml.univ.moviefinder;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;

import ml.univ.moviefinder.data.FavoritesStore;
import ml.univ.moviefinder.data.MovieRepository;
import ml.univ.moviefinder.databinding.ActivityDetailBinding;
import ml.univ.moviefinder.model.Movie;

public class DetailActivity extends AppCompatActivity {

    public static final String EXTRA_IMDB_ID = "extra_imdb_id";
    public static final String EXTRA_TITLE = "extra_title";
    public static final String EXTRA_YEAR = "extra_year";

    private ActivityDetailBinding binding;
    private FavoritesStore favoritesStore;
    private MovieRepository repository;

    private String imdbId;
    private String title;
    private String year;

    private Movie currentMovie;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityDetailBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        title = getIntent().getStringExtra(EXTRA_TITLE);
        year = getIntent().getStringExtra(EXTRA_YEAR);
        imdbId = getIntent().getStringExtra(EXTRA_IMDB_ID);

        binding.tvDetailTitle.setText(title != null ? title : "");
        binding.tvDetailYear.setText(year != null ? year : "");

        favoritesStore = new FavoritesStore(this);
        repository = new MovieRepository();

        currentMovie = new Movie(
                imdbId != null ? imdbId : "",
                title != null ? title : "",
                year != null ? year : "",
                null
        );

        binding.btnFavorite.setEnabled(
                imdbId != null && !imdbId.isEmpty()
        );

        updateFavoriteButton();

        binding.btnFavorite.setOnClickListener(v -> toggleFavorite());

        binding.btnShare.setOnClickListener(v -> shareMovie());

        loadMovieDetails();
    }

    private void loadMovieDetails() {
        if (imdbId == null || imdbId.isEmpty()) {
            binding.tvDetailPlot.setText("Identifiant IMDb indisponible.");
            return;
        }

        binding.detailProgress.setVisibility(View.VISIBLE);

        repository.getMovieDetails(imdbId, new MovieRepository.DetailCallback() {

            @Override
            public void onSuccess(Movie movie) {
                binding.detailProgress.setVisibility(View.GONE);

                currentMovie = movie;

                binding.tvDetailTitle.setText(
                        valueOrFallback(movie.getTitle(), title)
                );

                binding.tvDetailYear.setText(
                        valueOrFallback(movie.getYear(), year)
                );

                binding.tvDetailRating.setText(
                        "Note IMDb : " + valueOrFallback(
                                movie.getImdbRating(), "Non disponible"
                        )
                );

                binding.tvDetailDirector.setText(
                        "Realisateur : " + valueOrFallback(
                                movie.getDirector(), "Non disponible"
                        )
                );

                binding.tvDetailGenre.setText(
                        "Genre : " + valueOrFallback(
                                movie.getGenre(), "Non disponible"
                        )
                );

                binding.tvDetailRuntime.setText(
                        "Duree : " + valueOrFallback(
                                movie.getRuntime(), "Non disponible"
                        )
                );

                binding.tvDetailPlot.setText(
                        valueOrFallback(movie.getPlot(), "Resume non disponible.")
                );

                Glide.with(DetailActivity.this)
                        .load(movie.getPoster())
                        .placeholder(R.drawable.ic_movie_placeholder)
                        .error(R.drawable.ic_movie_placeholder)
                        .centerCrop()
                        .into(binding.ivDetailPoster);

                updateFavoriteButton();
            }

            @Override
            public void onError(String message) {
                binding.detailProgress.setVisibility(View.GONE);
                binding.tvDetailPlot.setText(message);
            }
        });
    }

    private void toggleFavorite() {
        if (currentMovie == null || imdbId == null || imdbId.isEmpty()) {
            return;
        }

        binding.btnFavorite.setEnabled(false);

        favoritesStore.isFavorite(imdbId, isFavorite -> {

            if (isFavorite) {
                favoritesStore.remove(imdbId);
                binding.btnFavorite.setText("Ajouter aux favoris");
            } else {
                favoritesStore.add(currentMovie);
                binding.btnFavorite.setText("Retirer des favoris");
            }

            binding.btnFavorite.setEnabled(true);
        });
    }

    private void updateFavoriteButton() {
        if (imdbId == null || imdbId.isEmpty()) {
            binding.btnFavorite.setEnabled(false);
            return;
        }

        favoritesStore.isFavorite(imdbId, isFavorite -> {
            binding.btnFavorite.setText(
                    isFavorite
                            ? "Retirer des favoris"
                            : "Ajouter aux favoris"
            );
        });
    }

    private String valueOrFallback(String value, String fallback) {
        if (value == null || value.trim().isEmpty()
                || "N/A".equalsIgnoreCase(value.trim())) {
            return fallback != null && !fallback.trim().isEmpty()
                    ? fallback
                    : "Non disponible";
        }

        return value;
    }

    private void shareMovie() {
        String movieTitle = title != null ? title : "Film";
        String movieYear = year != null ? year : "";

        String message = "Je te conseille le film "
                + movieTitle + " (" + movieYear + ").";

        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, message);

        startActivity(Intent.createChooser(
                shareIntent,
                "Partager ce film avec"
        ));
    }
}