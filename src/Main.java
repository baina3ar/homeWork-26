import fileRead.FileRead;
import models.Movie;
import service.MovieService;
import service.MovieSort;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Movie> movies = FileRead.readMovies();
        System.out.println("+---------------------------------------------+--------+-------------+----------------------+");
        System.out.printf("| %-43s | %-6s | %-11s | %-20s |%n",
                "Название", "Год", "Тип", "Режиссёр");
        System.out.println("+---------------------------------------------+--------+-------------+----------------------+");
        for (Movie movie : movies) {
            System.out.println(movie);
        }
        System.out.println("Введите название фильма: ");
        int searchQuery = sc.nextInt();
        List<Movie> foundMovies = MovieService.searchByYear(movies, searchQuery);
        for (Movie movie : foundMovies) {
            System.out.println(movie);
        }

    }
}
