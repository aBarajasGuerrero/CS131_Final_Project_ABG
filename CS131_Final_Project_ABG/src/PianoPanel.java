import java.util.List;
import java.util.ArrayList;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class PianoPanel extends JPanel {
  
	/**
	 * Arrays of type PianoKey representing keys.
	 */
	private PianoKey[] whiteKeys;
    private PianoKey[] blackKeys;
    private List<Integer> selectedPitches = new ArrayList<>();

    /**
     * Initializes piano interface and mouse interaction.
     */
    public PianoPanel() {
    	setPreferredSize(new Dimension(700, 250));
    	initializeKeys();
    
    	// MouseListener instead of KeyEvent
    	addMouseListener(new MouseAdapter() {
      
         @Override
         public void mousePressed(MouseEvent e) {
            PianoKey key = getKeyAt(e.getX(), e.getY());

            if (key != null) {
            int pitchClass = key.getMidiNote() % 12;
            
            if (selectedPitches.contains(pitchClass)) {
               selectedPitches.remove(Integer.valueOf(pitchClass));
               key.setPressed(false);
            } else if (selectedPitches.size() < 3) {
               selectedPitches.add(pitchClass);
               key.setPressed(true);
            }
            repaint();
            }
         }
      });
    }

    
    /**
     * Creates black and white keys.
     */
    private void initializeKeys() {

	    //Midi values
	    int[] whiteNotes = {60, 62, 64, 65, 67, 69, 71}; // Pitches: {c4, d4, e4, f4, g4, a4, b4}
	    int[] blackNotes = {61, 63, 66, 68, 70}; // Accidentals: {c#/db4, d#/eb4, f#/gb4, g#/ab4, a#/bb4}
	
	    whiteKeys = new PianoKey[7]; // Draw natural notes 
	    blackKeys = new PianoKey[5]; // Draw accidentals
	        
	    for (int i = 0; i < whiteNotes.length; i++) {
	      whiteKeys[i] = new PianoKey(whiteNotes[i], false);
	    }
	
	    for (int i = 0; i < blackNotes.length; i++) {
	      blackKeys[i] = new PianoKey(blackNotes[i], true);
	    }
	  }
	
	/**
	 * Draws keys and current selection status.
	 * @param g   
	 */
      @Override
	  protected void paintComponent(Graphics g) {
	    super.paintComponent(g);
	
	    int whiteWidth = getWidth() / 7;
	    int whiteHeight = getHeight();
	
	    // Draw white keys
	    for (int i = 0; i < whiteKeys.length; i++) {
	
	      int x = i * whiteWidth;
	      Rectangle bounds = new Rectangle(x, 0, whiteWidth, whiteHeight);
	
	      whiteKeys[i].setBounds(bounds);
	
	      g.setColor(whiteKeys[i].isPressed() ? Color.GREEN : Color.WHITE);
	      g.fillRect(x, 0, whiteWidth, whiteHeight);
	
	      g.setColor(Color.BLACK);
	      g.drawRect(x, 0, whiteWidth, whiteHeight);
	    }
	
	  // Draw black keys
	  int[] positions = {0, 1, 3, 4, 5};
	
	  int blackWidth = whiteWidth / 2;
	  int blackHeight = whiteHeight * 3 / 5;
	
	  for (int i = 0; i < blackKeys.length; i++) {
	
	    int x = (positions[i] + 1) * whiteWidth - blackWidth / 2;
	    
	    Rectangle bounds = new Rectangle(x, 0, blackWidth, blackHeight);
	
	    blackKeys[i].setBounds(bounds);
	
	    g.setColor(blackKeys[i].isPressed() ? Color.GREEN : Color.BLACK);
	    g.fillRect(x, 0, blackWidth, blackHeight);
	    
	    }
	  }
	
	  /**
	   * Finds key located at the specified coordinates.
	   * @param x horrizontal coordinate.
	   * @param y vertical coordinate.
	   * @return corresponding PianoKey, 
	   or null if there is no answer.
	   */
      private PianoKey getKeyAt(int x, int y) {
	    
	    // Check black keys first
	    for (PianoKey key : blackKeys) {
	      if (key.getBounds().contains(x, y)) {
	        return key;
	      }
	    }
	
	    // Then check white keys
	    for (PianoKey key : whiteKeys) {
	      if (key.getBounds().contains(x, y)) {
	        return key;
	      }
	    }
	
	    return null;
	  }
	   
	  /**
	   * Returns copy of current selected pitch classes. 
	   * @return
	   */
	  public List<Integer> getSelectedPitches() {
	      return new ArrayList<>(selectedPitches);
	   }
	
	  /**
	   * Clears selected pitches and resets
	   visual state of keys. 
	   */
	  public void clearSelection() {
		  selectedPitches.clear();
	      
	      for (PianoKey key : whiteKeys) {
	         key.setPressed(false);
	      }
	      
	      for (PianoKey key : blackKeys) {
	        key.setPressed(false);
	      }
	      repaint();
	   } 
	}