package ml.univ.moviefinder;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;

import java.util.List;

import ml.univ.moviefinder.adapter.MovieAdapter;
import ml.univ.moviefinder.data.FavoritesStore;
import ml.univ.moviefinder.databinding.ActivityFavoritesBinding;
import ml.univ.moviefinder.model.Movie;

public class FavoritesActivity extends AppCompatActivity {

    private ActivityFavoritesBinding binding;
    private FavoritesStore favoritesStore;
    private MovieAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityFavoritesBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setSupportActionBar(binding.toolbar);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        favoritesStore = new FavoritesStore(this);

        adapter = new MovieAdapter(this::openMovieDetails);

        binding.rvFavorites.setLayoutManager(
                new LinearLayoutManager(this)
        );

        binding.rvFavorites.setAdapter(adapter);

        favoritesStore.getAllFavorites().observe(this, this::displayFavorites);
    }

    private void displayFavorites(List<Movie> favoriteMovies) {

        adapter.setMovies(favoriteMovies);

        if (favoriteMovies == null || favoriteMovies.isEmpty()) {
            binding.tvEmpty.setVisibility(View.VISIBLE);
            binding.rvFavorites.setVisibility(View.GONE);
        } else {
            binding.tvEmpty.setVisibility(View.GONE);
            binding.rvFavorites.setVisibility(View.VISIBLE);
        }
    }

    private void openMovieDetails(Movie movie) {
        Intent intent = new Intent(
                FavoritesActivity.this,
                DetailActivity.class
        );

        intent.putExtra(DetailActivity.EXTRA_IMDB_ID, movie.getImdbId());
        intent.putExtra(DetailActivity.EXTRA_TITLE, movie.getTitle());
        intent.putExtra(DetailActivity.EXTRA_YEAR, movie.getYear());

        startActivity(intent);
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}