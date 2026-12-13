package models;

public class Director {
    public String getFullName() {
        return fullName;
    }

    private String fullName;

    @Override
    public String toString() {
        return fullName;
    }
}
