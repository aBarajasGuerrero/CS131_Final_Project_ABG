import java.awt.Rectangle;

/**
 * Helper class used to separate musical components
 * from graphical components 
 */
public class PianoKey {
  
  private int midiNote;
  private boolean black;
  private boolean pressed;
  private Rectangle bounds;

  /**
   * Returns MIDI note and visual properties.
   * @param midiNote
   * @param black
   */
  public PianoKey(int midiNote, boolean black) {

    this.midiNote = midiNote;
    this.black = black;
    this.pressed = false;
    this.bounds = new Rectangle();  
  }

  
  /**
   * Returns MIDI number associated with key and note.
   * @return
   */
  public int getMidiNote() { // Note: MIDI does not produce sound by itself.
	   return midiNote;
   }
 
  /**
   * Checks if key represents a black piano key.
   * @return
   */
  public boolean isBlack() {
	  return black;
  }

    
  /**
   * Checks if key is currently pressed.
   * @return
   */
  public boolean isPressed() {
        return pressed;
    }

  /**
   * Updates selection state of the key. 
   * @param pressed
   */
  public void setPressed(boolean pressed) {
        this.pressed = pressed;
    }

  /**
   * Returns rectangular boundaries of the key.
   * @return
   */
  public Rectangle getBounds() {
    return bounds;
  }

  /**
   * Updates rectangular boundaries of the key.
   * @param bounds
   */
  public void setBounds(Rectangle bounds) {
    this.bounds = bounds;
  
  }
}