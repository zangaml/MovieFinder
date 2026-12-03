package ml.univ.moviefinder.model;

import com.google.gson.Gson;

import org.junit.Test;

import static org.junit.Assert.*;

public class SearchResponseParsingTest {

    private final Gson gson = new Gson();

    @Test
    public void parse_success() {
        String json = "{\"Search\":[{\"Title\":\"Batman\",\"Year\":\"1989\",\"imdbID\":\"tt0096895\",\"Type\":\"movie\",\"Poster\":\"N/A\"}],\"totalResults\":\"1\",\"Response\":\"True\"}";

        SearchResponse response = gson.fromJson(json, SearchResponse.class);

        assertEquals("True", response.response);
        assertNotNull(response.results);
        assertEquals(1, response.results.size());
        assertEquals("Batman", response.results.get(0).getTitle());
        assertEquals("tt0096895", response.results.get(0).getImdbId());
    }

    @Test
    public void parse_error() {
        String json = "{\"Response\":\"False\",\"Error\":\"Movie not found!\"}";

        SearchResponse response = gson.fromJson(json, SearchResponse.class);

        assertEquals("False", response.response);
        assertNull(response.results);
        assertEquals("Movie not found!", response.error);
    }
}