package models;

import java.util.*;

public class CastMember {
    private String fullName;
    private String role;

    public String getFullName() {
        return fullName;
    }

    public String getRole() {
        return role;
    }

    @Override
    public String toString() {
        return String.format("| %-20s | %-20s |",
                fullName, role);
    }
    public static void printCast(List<Movie> movies) {
        List<CastMember> cast = new ArrayList<>();
        for (Movie movie : movies) {
            if (movie.getCast() != null) {
                for (CastMember member : movie.getCast()) {
                    boolean isDuplicate = false;
                    for (CastMember existing : cast) {
                        if (existing.getFullName().trim().equalsIgnoreCase(member.getFullName().trim()) &&
                                existing.getRole().trim().equalsIgnoreCase(member.getRole().trim())) {
                            isDuplicate = true;
                            break;
                        }
                    }
                    if (!isDuplicate) {
                        cast.add(member);
                    }
                }
            }
        }
        cast.sort(new Comparator<CastMember>() {
            @Override
            public int compare(CastMember o1, CastMember o2) {
                return o1.getFullName().trim().compareToIgnoreCase(o2.getFullName().trim());
            }
        });
        System.out.printf("| %-20s | %-20s |%n", "Актёр", "Роль");
        System.out.println("+----------------------+----------------------+");
        for (CastMember member : cast) {
            System.out.println(member);
        }
    }
}
