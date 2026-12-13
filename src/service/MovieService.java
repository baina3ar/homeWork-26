package service;

import models.Movie;

import java.util.ArrayList;
import java.util.List;

public class MovieService {
    public static List<Movie> searchByName(List<Movie> movies, String query) {
        List<Movie> result = new ArrayList<>();
        if (query == null || query.trim().isEmpty()) {
            return result;
        }
        String lowerQuery = query.toLowerCase().trim();
        for (Movie movie : movies) {
            if (movie.getName() != null && movie.getName().toLowerCase().contains(lowerQuery)) {
                result.add(movie);
            }
        }
        return result;
    }
}
