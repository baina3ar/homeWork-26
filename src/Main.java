import fileRead.FileRead;
import models.CastMember;
import models.Movie;
import service.MovieService;
import service.MovieSort;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Movie> movies = FileRead.readMovies();
//        System.out.println("+---------------------------------------------+--------+-------------+----------------------+");
//        System.out.printf("| %-43s | %-6s | %-11s | %-20s |%n",
//                "Название", "Год", "Тип", "Режиссёр");
//        System.out.println("+---------------------------------------------+--------+-------------+----------------------+");
//        for (Movie movie : movies) {
//            System.out.println(movie);
//        }
//        System.out.println("Введите название фильма: ");
//        String searchQuery = sc.nextLine();
//        List<Movie> foundMovies = MovieService.searchByName(movies, searchQuery);
//        CastMember.printCast(movies);
        System.out.println("Введите имя актера: ");
        String actorName = sc.nextLine();
        MovieService.printActor(movies, actorName);

    }
}
