package fileRead;

import com.google.gson.Gson;
import models.Movie;
import models.MovieContainer;

import java.io.FileReader;
import java.io.IOException;
import java.util.Collections;
import java.util.List;

public class FileRead {
    private static final String PATH = "src/data/movies.json";

    public static List<Movie> readMovies() {
        Gson gson = new Gson();
        try (FileReader reader = new FileReader(PATH)) {
            MovieContainer container = gson.fromJson(reader, MovieContainer.class);
            return container != null ? container.getMovies() : Collections.emptyList();
        } catch (IOException e) {
            System.err.println("Error" + e.getMessage());
            return Collections.emptyList();
        }
    }
}
