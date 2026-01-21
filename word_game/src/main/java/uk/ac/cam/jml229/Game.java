package uk.ac.cam.jml229;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.Point;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

import uk.ac.cam.jml229.grid.*;

public class Game extends JPanel {
  private static final long serialVersionUID = 1L;

  private GameEngine engine;
  private GridGUI gui;
  private Grid grid;
  private JLabel scoreLabel;
  private JLabel currentWordLabel;

  public Game() {
    buildGUI();
  }

  public void buildGUI() {
    final JFrame frame = new JFrame("Java Word Game");

    // Setup Grid and Engine
    TileCollection collection = new TileCollection();
    grid = new Grid(6, 6, collection);
    engine = new GameEngine(grid);

    // Setup Visuals
    gui = new GridGUI(grid);
    gui.setTileForeground(Color.black);
    gui.setTileBackground(Color.white);

    // Setup Controls Panel
    JPanel controls = new JPanel(new BorderLayout());
    scoreLabel = new JLabel("Score: 0");
    currentWordLabel = new JLabel("Word: ");
    JButton submitButton = new JButton("Submit Word");

    JPanel topPanel = new JPanel(new BorderLayout());
    topPanel.add(scoreLabel, BorderLayout.WEST);
    topPanel.add(currentWordLabel, BorderLayout.EAST);

    controls.add(topPanel, BorderLayout.NORTH);
    controls.add(submitButton, BorderLayout.SOUTH);

    // Action Listener for Tile Clicks
    gui.addActionListener(new ActionListener() {
      public void actionPerformed(ActionEvent actionEvent) {
        Tile source = (Tile) actionEvent.getSource();
        try {
          // Delegate logic to engine
          engine.toggleTile(source);
          updateVisuals();
        } catch (GameException e) {
          // Handle logic errors by showing a popup
          JOptionPane.showMessageDialog(frame, e.getMessage(), "Warning", JOptionPane.WARNING_MESSAGE);
        }
      }
    });

    // Action Listener for Submit
    submitButton.addActionListener(e -> {
      try {
        engine.submitWord();

        scoreLabel.setText("Score: " + engine.getScore());
        JOptionPane.showMessageDialog(frame, "Word Accepted!");

      } catch (GameException ex) {
        JOptionPane.showMessageDialog(frame, ex.getMessage(), "Invalid Word", JOptionPane.WARNING_MESSAGE);
      }
      updateVisuals();
    });
    // Frame Layout
    frame.getContentPane().setLayout(new BorderLayout());
    frame.getContentPane().add(gui, BorderLayout.CENTER);
    frame.getContentPane().add(controls, BorderLayout.SOUTH);

    frame.setTitle("Java Word Game");
    frame.pack();
    frame.setResizable(false);
    frame.toFront();
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.setVisible(true);
  }

  // Updates colors based on the engine state
  private void updateVisuals() {
    // Reset all tiles to default
    for (int y = 0; y < grid.height(); y++) {
      for (int x = 0; x < grid.width(); x++) {
        Point p = new Point(x, y);
        Tile t = grid.tileAt(p);

        // Colour logic
        if (t.isUsed()) {
          gui.setTileBackground(p, Color.LIGHT_GRAY); // Grey out used tiles
        } else {
          gui.setTileBackground(p, Color.WHITE); // Standard unused tiles
        }
      }
    }

    // Highlight selected tiles
    List<Tile> selection = engine.getSelection();
    for (Tile t : selection) {
      gui.setTileBackground(grid.positionOf(t), Color.decode("#ADD8E6")); // Light Blue
    }

    currentWordLabel.setText("Word: " + engine.getCurrentWord());
  }
}
