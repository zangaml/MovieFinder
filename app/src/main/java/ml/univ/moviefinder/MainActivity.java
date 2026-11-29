package ml.univ.moviefinder;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;

import ml.univ.moviefinder.adapter.MovieAdapter;
import ml.univ.moviefinder.databinding.ActivityMainBinding;
import ml.univ.moviefinder.viewmodel.MoviesViewModel;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "MovieFinder";

    private ActivityMainBinding binding;
    private MovieAdapter movieAdapter;
    private MoviesViewModel viewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        Log.d(TAG, "onCreate");

        EdgeToEdge.enable(this);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setSupportActionBar(binding.toolbar);

        ViewCompat.setOnApplyWindowInsetsListener(binding.main, (v, insets) -> {
            Insets bars = insets.getInsets(
                    WindowInsetsCompat.Type.systemBars()
            );

            v.setPadding(
                    bars.left,
                    bars.top,
                    bars.right,
                    bars.bottom
            );

            return insets;
        });

        movieAdapter = new MovieAdapter(movie -> {
            Intent intent = new Intent(MainActivity.this, DetailActivity.class);

            intent.putExtra(DetailActivity.EXTRA_IMDB_ID, movie.getImdbId());
            intent.putExtra(DetailActivity.EXTRA_TITLE, movie.getTitle());
            intent.putExtra(DetailActivity.EXTRA_YEAR, movie.getYear());

            startActivity(intent);
        });

        binding.rvMovies.setLayoutManager(
                new GridLayoutManager(
                        this,
                        getResources().getInteger(R.integer.span_count)
                )
        );

        binding.rvMovies.setAdapter(movieAdapter);

        viewModel = new ViewModelProvider(this).get(MoviesViewModel.class);

        viewModel.getMovies().observe(this, movies -> {
            movieAdapter.setMovies(movies);

            if (movies != null && !movies.isEmpty()) {
                binding.tvMessage.setText(
                        getString(R.string.msg_results, movies.size())
                );
            }
        });

        viewModel.getLoading().observe(this, isLoading -> {
            boolean loading = Boolean.TRUE.equals(isLoading);

            binding.progressBar.setVisibility(
                    loading ? android.view.View.VISIBLE : android.view.View.GONE
            );

            binding.btnSearch.setEnabled(!loading);
        });

        viewModel.getError().observe(this, message -> {
            if (message != null && !message.trim().isEmpty()) {
                binding.tvMessage.setText(message);
            }
        });

        binding.btnSearch.setOnClickListener(v -> onSearchClicked());
    }

    private void onSearchClicked() {
        String query = binding.etQuery.getText().toString().trim();

        if (query.isEmpty()) {
            binding.etQuery.setError(getString(R.string.msg_empty));
            viewModel.search("");
            binding.tvMessage.setText(R.string.msg_welcome);
            return;
        }

        binding.etQuery.setError(null);
        viewModel.search(query);
    }

    @Override
    protected void onStart() {
        super.onStart();
        Log.d(TAG, "onStart");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d(TAG, "onResume");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.d(TAG, "onPause");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.d(TAG, "onStop");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d(TAG, "onDestroy");
    }

    @Override
    public boolean onCreateOptionsMenu(android.view.Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(android.view.MenuItem item) {
        if (item.getItemId() == R.id.action_favorites) {
            Intent intent = new Intent(MainActivity.this, FavoritesActivity.class);
            startActivity(intent);
            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}