package uk.ac.cam.jml229;

// Exception for all game-logic errors
public class GameException extends Exception {
  public GameException(String message) {
    super(message);
  }
}

// Specific exception for when the adjacency rule is broken
class InvalidMoveException extends GameException {
  public InvalidMoveException(String message) {
    super(message);
  }
}
