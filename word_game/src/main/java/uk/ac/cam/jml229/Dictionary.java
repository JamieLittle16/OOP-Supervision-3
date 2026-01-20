package uk.ac.cam.jml229;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

public class Dictionary {

  // The single instance variable
  private static Dictionary instance;

  // The set of words
  private Set<String> validWords;

  // Private constructor prevents direct instantiation
  private Dictionary() {
    validWords = new HashSet<>();
    loadWords();
  }

  // Public accessor for the singleton instance
  public static synchronized Dictionary getInstance() {
    if (instance == null) {
      instance = new Dictionary();
    }
    return instance;
  }

  private void loadWords() {
    try (InputStream is = getClass().getResourceAsStream("/words.txt");
        BufferedReader reader = new BufferedReader(new InputStreamReader(is))) {

      if (is == null) {
        throw new RuntimeException("Dictionary file not found!");
      }

      // Use Streams to process the file, map to uppercase and collect
      validWords = reader.lines()
          .map(String::toUpperCase)
          .map(String::trim)
          .filter(s -> !s.isEmpty())
          .collect(Collectors.toSet());

      System.out.println("Loaded " + validWords.size() + " words.");

    } catch (Exception e) {
      System.err.println("Error loading dictionary: " + e.getMessage());
    }
  }

  public boolean contains(String word) {
    return validWords.contains(word.toUpperCase());
  }
}
