package ml.univ.moviefinder;

import ml.univ.moviefinder.model.Movie;

import android.net.Uri;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class MovieService {

    private static final String BASE_URL = "https://www.omdbapi.com/";

    public List<Movie> searchMovies(String query) throws Exception {

        List<Movie> movies = new ArrayList<>();

        String urlString = Uri.parse(BASE_URL)
                .buildUpon()
                .appendQueryParameter("apikey", BuildConfig.OMDB_API_KEY)
                .appendQueryParameter("s", query)
                .appendQueryParameter("type", "movie")
                .build()
                .toString();

        HttpURLConnection connection = null;

        try {
            URL url = new URL(urlString);

            connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");
            connection.setConnectTimeout(15000);
            connection.setReadTimeout(15000);

            int responseCode = connection.getResponseCode();

            InputStream stream = responseCode >= 200 && responseCode < 300
                    ? connection.getInputStream()
                    : connection.getErrorStream();

            if (stream == null) {
                throw new Exception("Impossible de contacter OMDb.");
            }

            StringBuilder response = new StringBuilder();

            try (BufferedReader reader = new BufferedReader(
                    new InputStreamReader(stream, StandardCharsets.UTF_8))) {

                String line;

                while ((line = reader.readLine()) != null) {
                    response.append(line);
                }
            }

            JSONObject json = new JSONObject(response.toString());

            if ("False".equalsIgnoreCase(json.optString("Response"))) {
                throw new Exception(json.optString(
                        "Error",
                        "Aucun film trouvÃ©."
                ));
            }

            JSONArray results = json.optJSONArray("Search");

            if (results == null) {
                return movies;
            }

            for (int i = 0; i < results.length(); i++) {

                JSONObject item = results.getJSONObject(i);

                movies.add(new Movie(
                        item.optString("Title"),
                        item.optString("Year"),
                        item.optString("Poster"),
                        item.optString("imdbID")
                ));
            }

            return movies;

        } finally {
            if (connection != null) {
                connection.disconnect();
            }
        }
    }
}
