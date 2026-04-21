package com.amazonaws.samples.appconfig.movies;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Service class demonstrating legacy patterns that need modernization.
 * This class contains intentionally outdated code patterns for workshop transformation.
 */
public class MovieAnalyticsService {
    
    /**
     * Legacy pattern: Traditional loops for filtering and mapping
     * Should be transformed to: Stream API with filter and map
     */
    public List<String> getHighRatedMovieTitles(List<Movie> movies) {
        return movies.stream()
            .filter(movie -> movie.getRating() > 4.0)
            .map(movie -> movie.getTitle().toUpperCase())
            .toList();
    }
    
    /**
     * Legacy pattern: Manual counting with loops
     * Should be transformed to: Stream count with filter
     */
    public int countMoviesByGenre(List<Movie> movies, String genre) {
        return (int) movies.stream()
            .filter(movie -> movie.getGenre().equals(genre))
            .count();
    }
    
    /**
     * Legacy pattern: StringBuffer instead of StringBuilder
     * Should be transformed to: StringBuilder or Stream joining
     */
    public String generateMovieReport(List<Movie> movies) {
        return movies.stream()
            .map(movie -> "Title: " + movie.getTitle() + "\n"
                + "Rating: " + movie.getRating() + "\n"
                + "Genre: " + movie.getGenre() + "\n"
                + "---\n")
            .collect(Collectors.joining());
    }
    
    /**
     * Legacy pattern: Anonymous class instead of lambda
     * Should be transformed to: Lambda expression or method reference
     */
    public List<Movie> sortMoviesByRating(List<Movie> movies) {
        return movies.stream()
            .sorted(Comparator.comparingDouble(Movie::getRating).reversed())
            .toList();
    }
    
    /**
     * Legacy pattern: Manual null checking instead of Optional
     * Should be transformed to: Optional usage
     */
    public String getMovieDescription(Movie movie) {
        return Optional.ofNullable(movie)
            .map(Movie::getDescription)
            .orElse("No description available");
    }
    
    /**
     * Legacy pattern: Traditional switch statement
     * Should be transformed to: Switch expression (Java 14+)
     */
    public String getGenreDescription(String genre) {
        return switch (genre) {
            case "ACTION" -> "High-energy entertainment with thrilling sequences";
            case "COMEDY" -> "Humorous and light-hearted entertainment";
            case "DRAMA" -> "Serious and thought-provoking storytelling";
            case "HORROR" -> "Suspenseful and frightening entertainment";
            case "ROMANCE" -> "Love stories and romantic relationships";
            default -> "General entertainment";
        };
    }
    
    /**
     * Legacy pattern: Multiple loops for complex operations
     * Should be transformed to: Single stream with multiple operations
     */
    public Map<String, Double> getAverageRatingByGenre(List<Movie> movies) {
        return movies.stream()
            .collect(Collectors.groupingBy(
                Movie::getGenre,
                Collectors.averagingDouble(Movie::getRating)
            ));
    }
    
    /**
     * Legacy pattern: Nested loops for finding relationships
     * Should be transformed to: Stream operations with flatMap
     */
    public List<String> findMoviesWithSimilarRatings(List<Movie> movies, double targetRating, double tolerance) {
        return movies.stream()
            .filter(movie -> Math.abs(movie.getRating() - targetRating) <= tolerance)
            .map(Movie::getTitle)
            .distinct()
            .toList();
    }
}
