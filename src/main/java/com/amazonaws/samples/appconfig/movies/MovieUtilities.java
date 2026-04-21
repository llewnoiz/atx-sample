package com.amazonaws.samples.appconfig.movies;

import java.util.*;
import java.util.stream.Collectors;
import java.io.*;

/**
 * Utility class with legacy patterns for file handling and data processing.
 */
public class MovieUtilities {
    
    /**
     * Legacy pattern: Raw types usage
     * Should be transformed to: Proper generics
     */
    public List<Movie> processMovieData(List<Movie> movies) {
        return movies.stream()
            .filter(movie -> movie.getRating() > 3.0)
            .toList();
    }
    
    /**
     * Legacy pattern: Try-catch without try-with-resources
     * Should be transformed to: Try-with-resources
     */
    public String readMovieDataFromFile(String filename) {
        try (FileReader reader = new FileReader(filename);
             BufferedReader bufferedReader = new BufferedReader(reader)) {
            StringBuilder content = new StringBuilder();
            String line;
            while ((line = bufferedReader.readLine()) != null) {
                content.append(line).append("\n");
            }
            return content.toString();
        } catch (IOException e) {
            throw new RuntimeException("Error reading file: " + filename, e);
        }
    }
    
    /**
     * Legacy pattern: Multi-line string concatenation
     * Should be transformed to: Text blocks (Java 15+)
     */
    public String generateMovieHtml(Movie movie) {
        return """
            <div class="movie">
              <div class="header">
                <h2>%s</h2>
                <span class="rating">★ %s</span>
              </div>
              <div class="content">
                <p class="genre">Genre: %s</p>
                <p class="description">%s</p>
              </div>
            </div>""".formatted(movie.getTitle(), movie.getRating(),
                               movie.getGenre(), movie.getDescription());
    }
    
    /**
     * Legacy pattern: Manual JSON-like string building
     * Should be transformed to: Text blocks with formatting
     */
    public String generateMovieJson(Movie movie) {
        return """
            {
              "title": "%s",
              "rating": %s,
              "genre": "%s",
              "description": "%s",
              "year": %d
            }""".formatted(movie.getTitle(), movie.getRating(),
                          movie.getGenre(), movie.getDescription(), movie.getYear());
    }
    
    /**
     * Legacy pattern: Imperative style data validation
     * Should be transformed to: Functional validation with streams
     */
    public List<String> validateMovieData(List<Movie> movies) {
        return movies.stream()
            .flatMap(movie -> {
                List<String> errors = new ArrayList<>();
                if (movie.getTitle() == null || movie.getTitle().trim().isEmpty()) {
                    errors.add("Movie title cannot be empty");
                }
                if (movie.getRating() < 0.0 || movie.getRating() > 10.0) {
                    errors.add("Movie rating must be between 0.0 and 10.0: " + movie.getTitle());
                }
                if (movie.getGenre() == null || movie.getGenre().trim().isEmpty()) {
                    errors.add("Movie genre cannot be empty: " + movie.getTitle());
                }
                if (movie.getYear() < 1900 || movie.getYear() > 2030) {
                    errors.add("Movie year seems invalid: " + movie.getTitle());
                }
                return errors.stream();
            })
            .toList();
    }
    
    /**
     * Legacy pattern: Manual file writing with verbose exception handling
     * Should be transformed to: Modern file operations
     */
    public void writeMovieDataToFile(List<Movie> movies, String filename) {
        try (FileWriter writer = new FileWriter(filename);
             PrintWriter printWriter = new PrintWriter(writer)) {
            for (Movie movie : movies) {
                printWriter.println(movie.getTitle() + "," + 
                                  movie.getRating() + "," + 
                                  movie.getGenre() + "," + 
                                  movie.getYear());
            }
        } catch (IOException e) {
            throw new RuntimeException("Error writing to file: " + filename, e);
        }
    }
    
    /**
     * Legacy pattern: String concatenation in loops
     * Should be transformed to: StringBuilder or String.join
     */
    public String createMovieList(List<Movie> movies) {
        return movies.stream()
            .map(movie -> "%s (%d)".formatted(movie.getTitle(), movie.getYear()))
            .collect(Collectors.joining(", "));
    }
}
