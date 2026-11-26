package ml.univ.moviefinder.model;

import java.util.ArrayList;
import java.util.List;

public class FakeData {

    public static List<Movie> getMovies() {

        List<Movie> movies = new ArrayList<>();

        movies.add(new Movie("tt1375666", "Inception", "2010", null));
        movies.add(new Movie("tt0468569", "The Dark Knight", "2008", null));
        movies.add(new Movie("tt0816692", "Interstellar", "2014", null));
        movies.add(new Movie("tt0133093", "The Matrix", "1999", null));
        movies.add(new Movie("tt0110912", "Pulp Fiction", "1994", null));
        movies.add(new Movie("tt0109830", "Forrest Gump", "1994", null));
        movies.add(new Movie("tt0137523", "Fight Club", "1999", null));
        movies.add(new Movie("tt0068646", "The Godfather", "1972", null));
        movies.add(new Movie("tt0172495", "Gladiator", "2000", null));
        movies.add(new Movie("tt0120338", "Titanic", "1997", null));

        return movies;
    }
}