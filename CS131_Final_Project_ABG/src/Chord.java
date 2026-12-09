import java.util.List;
import java.util.Set;
import java.util.HashSet;

public abstract class Chord {
  
   private final String root;
   private final List<Integer> pitches;

  
  /**
   * Instantiates chord with its root
   * and pitch classes.
   * @param root
   * @param pitches
   */
  protected Chord(String root, List<Integer> pitches) {
     this.root = root;
     this.pitches = List.copyOf(pitches); // .copyOf ensures no modification of pitches attribute
  }

  /**
   * Returns root of a chord.
   * @return
   */
  public String getRoot() {
    return root;
  }

  /**
   * Returns pitch classes belonging to the chord.
   * @return
   */
  public List<Integer> getPitches() {
    return pitches;
  }

  /**
   * Of MusicTheory.Quality return type.
   * @return quality
   */
  public abstract MusicTheory.Quality getQuality();
   
    
  /**
   * Check player's answer
   * regardless of order
   * @param playerAnswer
   * @return
   */
  public boolean matches(List<Integer> playerAnswer) {
   
     if (playerAnswer == null || playerAnswer.size() != 3) {
       return false;
     } 
     
     // Ignores duplicates/order
     Set<Integer> expected = new HashSet<>(pitches);
     Set<Integer> submitted = new HashSet<>(playerAnswer);

     if (submitted.size() != 3) {
       return false;
     }
     // true if equals
     return submitted.equals(expected);
    
  }
   
   /**
    * 
    */
   @Override
   public String toString() {
      return root + " " + getQuality();
   }
}