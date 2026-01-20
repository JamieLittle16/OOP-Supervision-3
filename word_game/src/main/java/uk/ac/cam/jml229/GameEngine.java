package uk.ac.cam.jml229;

import java.awt.Point;
import java.util.ArrayList;
import java.util.List;

import uk.ac.cam.jml229.grid.*;

public class GameEngine {
  private final Grid grid;
  private final List<Tile> currentSelection;
  private int score;

  public GameEngine(Grid grid) {
    this.grid = grid;
    this.currentSelection = new ArrayList<>();
    this.score = 0;
  }

  // Handles logic for adding/removing tiles from selection
  public void toggleTile(Tile tile) throws GameException {
    // Handle Deselection
    if (currentSelection.contains(tile)) {
      handleDeselection(tile);
      return;
    }

    // Handle Adjacency Rule
    if (!currentSelection.isEmpty()) {
      Tile lastTile = currentSelection.get(currentSelection.size() - 1);
      if (!isAdjacent(lastTile, tile)) {
        // Throw custom exception if rule is violated
        throw new InvalidMoveException("You can only select adjacent tiles!");
      }
    }

    // Add to selection
    currentSelection.add(tile);
    tile.active(true); // Visual indicator flag in Tile class
  }

  private void handleDeselection(Tile tile) {
    int index = currentSelection.indexOf(tile);

    // Remove all tiles that came after the clicked tile
    // We create a copy of the sublist to avoid ConcurrentModificationException
    List<Tile> tilesToRemove = new ArrayList<>(
        currentSelection.subList(index + 1, currentSelection.size()));

    for (Tile t : tilesToRemove) {
      t.active(false); // Turn off visual flag
      currentSelection.remove(t);
    }
  }

  private boolean isAdjacent(Tile t1, Tile t2) {
    Point p1 = grid.positionOf(t1);
    Point p2 = grid.positionOf(t2);

    // Check if x and y distance is at most 1 (includes diagonals)
    return Math.abs(p1.x - p2.x) <= 1 && Math.abs(p1.y - p2.y) <= 1;
  }

  public boolean submitWord() {
    String word = getCurrentWord();

    // Use the Singleton Dictionary instance
    if (Dictionary.getInstance().contains(word)) {
      calculateScore(word);
      clearSelection();
      return true;
    }
    return false;
  }

  private void calculateScore(String word) {
    int wordValue = 0;
    for (Tile t : currentSelection) {
      wordValue += t.value();
    }
    // Multiply by length to encourage longer words
    this.score += (wordValue * word.length());
  }

  public void clearSelection() {
    for (Tile t : currentSelection) {
      t.active(false);
    }
    currentSelection.clear();
  }

  public String getCurrentWord() {
    StringBuilder sb = new StringBuilder();
    for (Tile t : currentSelection) {
      sb.append(t.letter());
    }
    return sb.toString();
  }

  public int getScore() {
    return score;
  }

  // Return a copy or unmodifiable view to protect internal state [cite: 1135]
  public List<Tile> getSelection() {
    return new ArrayList<>(currentSelection);
  }
}
