import fileRead.FileRead;
import models.Movie;

import java.util.List;

public class Main {
    static void main(String[] args) {
        List<Movie> movies = FileRead.readMovies();
        for (Movie movie : movies) {
            System.out.println(movie);
        }
    }
}
