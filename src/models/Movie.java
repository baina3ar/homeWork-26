package models;

import java.util.List;

public class Movie {
    private String name;
    private int year;
    private String description;
    private Director director;
    private List<CastMember> cast;

    public String getName() {
        return name;
    }

    public List<CastMember> getCast() {
        return cast;
    }

    public Director getDirector() {
        return director;
    }

    public String getDescription() {
        return description;
    }

    public int getYear() {
        return year;
    }

    @Override
    public String toString() {
        return "Movie{" +
                "name='" + name + '\'' +
                ", year=" + year +
                ", description='" + description + '\'' +
                ", director=" + director +
                '}';
    }
}
