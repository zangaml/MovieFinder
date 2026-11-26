package ml.univ.moviefinder;

import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.GridLayoutManager;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import ml.univ.moviefinder.adapter.MovieAdapter;
import ml.univ.moviefinder.model.FakeData;
import ml.univ.moviefinder.model.Movie;
import ml.univ.moviefinder.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private MovieAdapter movieAdapter;
    private List<Movie> allMovies;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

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

        // Chargement des 10 films fictifs
        allMovies = FakeData.getMovies();

        // Initialisation de l'adaptateur et du clic sur un film
        movieAdapter = new MovieAdapter(movie -> {
            Toast.makeText(
                    MainActivity.this,
                    movie.getTitle() + " (" + movie.getYear() + ")",
                    Toast.LENGTH_SHORT
            ).show();
        });

        // Configuration de la RecyclerView
        binding.rvMovies.setLayoutManager(
                new GridLayoutManager(this, getResources().getInteger(R.integer.span_count))
        );

        binding.rvMovies.setAdapter(movieAdapter);

        // Affichage initial des 10 films
        movieAdapter.setMovies(allMovies);

        // Action du bouton Rechercher
        binding.btnSearch.setOnClickListener(v -> onSearchClicked());
    }

    private void onSearchClicked() {

        String query = binding.etQuery.getText()
                .toString()
                .trim()
                .toLowerCase(Locale.ROOT);

        if (query.isEmpty()) {
            binding.etQuery.setError(getString(R.string.msg_empty));
            movieAdapter.setMovies(allMovies);
            binding.tvMessage.setText(R.string.msg_welcome);
            return;
        }

        // Filtrage local des films par titre
        List<Movie> filteredMovies = new ArrayList<>();

        for (Movie movie : allMovies) {
            if (movie.getTitle()
                    .toLowerCase(Locale.ROOT)
                    .contains(query)) {

                filteredMovies.add(movie);
            }
        }

        movieAdapter.setMovies(filteredMovies);

        if (filteredMovies.isEmpty()) {
            binding.tvMessage.setText(R.string.msg_no_result);
        } else {
            binding.tvMessage.setText(
                    getString(R.string.msg_results, filteredMovies.size())
            );
        }
    }
}