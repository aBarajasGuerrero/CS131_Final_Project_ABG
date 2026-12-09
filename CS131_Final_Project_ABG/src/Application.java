
import javax.swing.*;
import java.awt.*;

/**
 * Initializes graphical components and game.
 * @author Amir Barajas Guerrero
 */
public class Application {
	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> {
			
		 Game game = new Game();
         PianoPanel piano = new PianoPanel();
         
         // Create window
         JFrame frame = new JFrame("PianoScript");
         frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
         frame.setSize(750, 450);
         frame.setLayout(new BorderLayout(10, 10));

         // Top panel: chord, score, and lives
         JPanel topPanel = new JPanel(new GridLayout(3, 1));

         JLabel chordLabel = new JLabel(
            "Identify: " + game.getCurrentChord(),SwingConstants.CENTER
         );

         JLabel scoreLabel = new JLabel(
            "Score: " + game.getScore(),
            SwingConstants.CENTER
         );
         
         JLabel livesLabel = new JLabel("Lives: " + game.getLives(), SwingConstants.CENTER);

         topPanel.add(chordLabel);
         topPanel.add(scoreLabel);
         topPanel.add(livesLabel);

         // Bottom panel: feedback and submit button
         JPanel bottomPanel = new JPanel();
         JLabel feedbackLabel = new JLabel("Select three notes.");
         JButton submitButton = new JButton("Submit Answer");
         JButton restartButton = new JButton("Restart");

         bottomPanel.add(feedbackLabel);
         bottomPanel.add(submitButton);
         bottomPanel.add(restartButton);

         // Add components to window
         frame.add(topPanel, BorderLayout.NORTH);
         frame.add(piano, BorderLayout.CENTER);
         frame.add(bottomPanel, BorderLayout.SOUTH);

         // Submit button behavior
         submitButton.addActionListener(e -> {
            
        	 if (piano.getSelectedPitches().size() != 3) {
               feedbackLabel.setText("Select exactly three notes!");
               return;
            }

         boolean correct = game.submitAnswer(piano.getSelectedPitches());

         piano.clearSelection();
         
            if (correct) {
               feedbackLabel.setText("Correct!");
            } else {
               feedbackLabel.setText("Incorrect!");
            }
   
            // Update score and lives
            scoreLabel.setText("Score: " + game.getScore());
            livesLabel.setText("Lives: " + game.getLives());
   
            // Check if the game has ended
            if (game.isGameOver()) {
               chordLabel.setText("Game Over!");
               
               feedbackLabel.setText("Final score: " + game.getScore());
               submitButton.setEnabled(false);
            } else {
               // Generate next chord
               game.startNewRound();
               chordLabel.setText("Identify: " + game.getCurrentChord());
            }
         });

         restartButton.addActionListener(e -> {
            game.restart();
            
            piano.clearSelection();
            chordLabel.setText("Identify: " + game.getCurrentChord());
            scoreLabel.setText("Score: " + game.getScore());
            livesLabel.setText("Lives: " + game.getLives());
            feedbackLabel.setText("Select three notes.");
            submitButton.setEnabled(true);
         });
         
         frame.setLocationRelativeTo(null);
         frame.setVisible(true);

      });
   }
}