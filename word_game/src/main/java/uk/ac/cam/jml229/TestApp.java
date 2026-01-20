package uk.ac.cam.jml229;

import javax.swing.SwingUtilities;

public class TestApp {
  public static void main(String[] args) {
    // Run GUI
    SwingUtilities.invokeLater(() -> {
      new Game();
    });
  }
}
