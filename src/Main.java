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
        printMovies(movies);
        while (true) {
            System.out.println();
            System.out.println("1. Найти фильм");
            System.out.println("2. Сортировать фильмы");
            System.out.println("3. Показать всех актеров");
            System.out.println("0. Выход");
            int choice = sc.nextInt();
            sc.nextLine();
            if (choice == 0) {
                System.out.println("Выход из программы");
                break;
            }
            if (choice == 1) {
                System.out.println("1. По названию");
                System.out.println("2. По имени режиссёра");
                System.out.println("3. По имени актёра");
                System.out.println("4. По году выпуска");
                int search = sc.nextInt();
                sc.nextLine();
                switch (search) {
                    case 1:
                        System.out.print("Введите название фильма: ");
                        String nameQuery = sc.nextLine();
                        printMovies(MovieService.searchByName(movies, nameQuery));
                        break;
                    case 2:
                        System.out.print("Введите имя режиссёра: ");
                        String dirQuery = sc.nextLine();
                        printMovies(MovieService.searchByDirector(movies, dirQuery));
                        break;
                    case 3:
                        System.out.print("Введите имя актёра: ");
                        String actorQuery = sc.nextLine();
                        MovieService.printActor(movies, actorQuery);
                        break;
                    case 4:
                        System.out.print("Введите год выпуска: ");
                        int yearQuery = sc.nextInt();
                        sc.nextLine();
                        printMovies(MovieService.searchByYear(movies, yearQuery));
                        break;
                    default:
                        System.out.println("Неверный пункт меню.");
                }
            } else if (choice == 2) {
                System.out.println("1. По году (по возрастанию)");
                System.out.println("2. По году (по убыванию)");
                System.out.println("3. По названию (A > Z)");
                System.out.println("4. По названию (Z > A)");
                System.out.println("5. По режиссёру (A > Z)");
                System.out.println("6. По режиссёру (Z > A)");
                int sort = sc.nextInt();
                sc.nextLine();
                switch (sort) {
                    case 1:
                        printMovies(MovieSort.sortByYearAsc(movies));
                        break;
                    case 2:
                        printMovies(MovieSort.sortByYearDesc(movies));
                        break;
                    case 3:
                        printMovies(MovieSort.sortByNameAsc(movies));
                        break;
                    case 4:
                        printMovies(MovieSort.sortByNameDesc(movies));
                        break;
                    case 5:
                        printMovies(MovieSort.sortByDirectorAsc(movies));
                        break;
                    case 6:
                        printMovies(MovieSort.sortByDirectorDesc(movies));
                        break;
                    default:
                        System.out.println("Неверный пуект меню");
                }
            } else if (choice == 3) {
                CastMember.printCast(movies);
            } else {
                System.out.println("Неверный пункт меню");
            }
        }

    }
    public static void printMovies(List<Movie> movies) {
        if (movies == null || movies.isEmpty()) {
            System.out.println("Ничего не найдено.");
            return;
        }
        System.out.printf("| %-43s | %-6s | %-11s | %-20s |%n",
                "Название", "Год", "Тип", "Режиссёр");
        System.out.println("+---------------------------------------------+--------+-------------+----------------------+");
        for (Movie movie : movies) {
            System.out.println(movie);
        }
    }
}
