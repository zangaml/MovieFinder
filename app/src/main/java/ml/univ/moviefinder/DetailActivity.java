package ml.univ.moviefinder;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import ml.univ.moviefinder.data.FavoritesStore;
import ml.univ.moviefinder.databinding.ActivityDetailBinding;

public class DetailActivity extends AppCompatActivity {

    public static final String EXTRA_IMDB_ID = "extra_imdb_id";
    public static final String EXTRA_TITLE = "extra_title";
    public static final String EXTRA_YEAR = "extra_year";

    private ActivityDetailBinding binding;
    private FavoritesStore favoritesStore;
    private String imdbId;
    private String title;
    private String year;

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

        updateFavoriteButton();

        binding.btnFavorite.setOnClickListener(v -> {
            if (imdbId != null && !imdbId.isEmpty()) {
                favoritesStore.toggle(imdbId);
                updateFavoriteButton();
            }
        });

        binding.btnShare.setOnClickListener(v -> shareMovie());
    }

    private void updateFavoriteButton() {
        if (imdbId == null || imdbId.isEmpty()) {
            binding.btnFavorite.setEnabled(false);
            return;
        }

        if (favoritesStore.isFavorite(imdbId)) {
            binding.btnFavorite.setText("Retirer des favoris");
        } else {
            binding.btnFavorite.setText("Ajouter aux favoris");
        }
    }

    private void shareMovie() {
        String movieTitle = title != null ? title : "Film";
        String movieYear = year != null ? year : "";

        String message = "Je te conseille le film "
                + movieTitle + " (" + movieYear + ").";

        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, message);

        Intent chooser = Intent.createChooser(
                shareIntent,
                "Partager ce film avec"
        );

        startActivity(chooser);
    }
}