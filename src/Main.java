import fileRead.FileRead;
import models.Movie;

import java.util.List;

public class Main {
    static void main(String[] args) {
        List<Movie> movies = FileRead.readMovies();
        System.out.println("+---------------------------------------------+--------+-------------+----------------------+");
        System.out.printf("| %-43s | %-6s | %-11s | %-20s |%n",
                "Название", "Год", "Тип", "Режиссёр");
        System.out.println("+---------------------------------------------+--------+-------------+----------------------+");
        for (Movie movie : movies) {
            System.out.println(movie);
        }
    }
}
