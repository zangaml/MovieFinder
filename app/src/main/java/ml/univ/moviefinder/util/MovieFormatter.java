package ml.univ.moviefinder.util;

public class MovieFormatter {

    public static String valueOrDefault(String value) {
        if (value == null) {
            return "Non renseigné";
        }

        String trimmed = value.trim();

        if (trimmed.isEmpty() || trimmed.equalsIgnoreCase("N/A")) {
            return "Non renseigné";
        }

        return trimmed;
    }

    public static boolean hasPoster(String poster) {
        return poster != null && poster.startsWith("http");
    }
}