package service;

import models.CastMember;
import models.Movie;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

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
    public static List<Movie> searchByActor(List<Movie> movies, String actorName) {
        List<Movie> result = new ArrayList<>();
        if (actorName == null || actorName.trim().isEmpty()) {
            return result;
        }
        String lowerQuery = actorName.toLowerCase().trim();
        for (Movie movie : movies) {
            if (movie.getCast() != null) {
                for (CastMember member : movie.getCast()) {
                    if (member.getFullName() != null && member.getFullName().toLowerCase().contains(lowerQuery)) {
                        result.add(movie);
                        break;
                    }
                }
            }
        }
        return result;
    }
    public static List<Movie> searchByDirector(List<Movie> movies, String directorName) {
        List<Movie> result = new ArrayList<>();
        if (directorName == null || directorName.trim().isEmpty()) {
            return result;
        }
        String lowerQuery = directorName.toLowerCase().trim();
        for (Movie movie : movies) {
            if (movie.getDirector() != null && movie.getDirector().getFullName() != null) {
                if (movie.getDirector().getFullName().toLowerCase().contains(lowerQuery)) {
                    result.add(movie);
                }
            }
        }
        return result;
    }
    public static List<Movie> searchByYear(List<Movie> movies, int year) {
        List<Movie> result = new ArrayList<>();
        for (Movie movie : movies) {
            if (movie.getYear() == year) {
                result.add(movie);
            }
        }
        return result;
    }
    public static void printActor(List<Movie> movies, String actorName) {
        if (actorName == null || actorName.trim().isEmpty()) {
            System.out.println("Вы не ввели имя актёра.");
            return;
        }
        String lowerQuery = actorName.toLowerCase().trim();
        boolean found = false;
        System.out.printf("| %-43s | %-20s |%n", "Фильм", "Роль");
        System.out.println("+---------------------------------------------+----------------------+");
        for (Movie movie : movies) {
            if (movie.getCast() != null) {
                for (CastMember member : movie.getCast()) {
                    if (member.getFullName() != null &&
                            member.getFullName().toLowerCase().contains(lowerQuery)) {
                        System.out.printf("| %-43s | %-20s |%n",
                                movie.getName().trim(), member.getRole().trim());
                        found = true;
                    }
                }
            }
        }
        if (!found) {
            System.out.printf("| %-66s |%n", "Актёр '" + actorName + "' не найден.");
        }
    }
}
