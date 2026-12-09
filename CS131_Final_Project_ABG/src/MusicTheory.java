import java.util.List;
import java.util.ArrayList;
import java.util.Locale; // Handles string formating


public class MusicTheory {
   
   private static final List<String> CHROMATIC_NOTES = List.of(
     "C", "C#", "D", "D#", "E", "F", "F#", "G", "G#", "A", "A#", "B"
   );
   private static final List<String> NATURAL_NOTES = List.of(
     "C", "D", "E", "F", "G", "A", "B"
   );
   /**
    * public attribute: 
    * Chord and child classes need access to it
    */
   public enum Quality { 
     MAJOR,
     MINOR,
     DIMINISHED
   }

   /*
    * Private constructor
    * prevents instantiation of the class
    */
   private MusicTheory() {}

   /**
    * Converts note into corresponding pitch class
    * @param note
    * @return
    */
   public static int getPitchClass(String note) {
      if (note == null) {
         throw new IllegalArgumentException("Note cannot be null");
      }
      note = note.trim().toUpperCase(Locale.ROOT);
      
      if (!NATURAL_NOTES.contains(note)) {
         throw new IllegalArgumentException("Invalid note " + note);
      }
      
      return CHROMATIC_NOTES.indexOf(note);
   }

   /**
    * Calculates the pitch classes of a chord
    * into corresponding pitch class   
    * @param rootPitchClass
    * @param intervals
    * @return
    */
   public static List<Integer> calculatePitches(int rootPitchClass, List<Integer> intervals) {  
      List<Integer> pitches = new ArrayList<>();
      
      for (int interval : intervals) { // Enhanced for loop. Good for collections 
         int pitch = (rootPitchClass + interval) % 12;
         pitches.add(pitch);
      }

      return pitches;
   }

}