package service;

import models.Movie;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class MovieSort {
    public static List<Movie> sortByYearAsc(List<Movie> movies) {
        List<Movie> sorted = new ArrayList<>(movies);
        sorted.sort(new Comparator<Movie>() {
            @Override
            public int compare(Movie o1, Movie o2) {
                return Integer.compare(o1.getYear(), o2.getYear());
            }
        });
        return sorted;
    }
    public static List<Movie> sortByYearDesc(List<Movie> movies) {
        List<Movie> sorted = new ArrayList<>(movies);
        sorted.sort(new Comparator<Movie>() {
            @Override
            public int compare(Movie o1, Movie o2) {
                return Integer.compare(o2.getYear(), o1.getYear());
            }
        });
        return sorted;
    }
    public static List<Movie> sortByNameAsc(List<Movie> movies) {
        List<Movie> sorted = new ArrayList<>(movies);
        sorted.sort(new Comparator<Movie>() {
            @Override
            public int compare(Movie o1, Movie o2) {
                return o1.getName().compareToIgnoreCase(o2.getName());
            }
        });
        return sorted;
    }
    public static List<Movie> sortByNameDesc(List<Movie> movies) {
        List<Movie> sorted = new ArrayList<>(movies);
        sorted.sort(new Comparator<Movie>() {
            @Override
            public int compare(Movie o1, Movie o2) {
                return o2.getName().compareToIgnoreCase(o1.getName());
            }
        });
        return sorted;
    }
}
