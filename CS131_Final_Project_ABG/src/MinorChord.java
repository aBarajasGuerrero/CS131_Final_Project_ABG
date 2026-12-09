import java.util.List;

public class MinorChord extends Chord {

   private static final List<Integer> INTERVALS = List.of(0, 3, 7);
   
   /**
    * Creates minor chord using specified root note.
    * @param root
    */
   public MinorChord(String root) {
      super(root, MusicTheory.calculatePitches(
         MusicTheory.getPitchClass(root), INTERVALS
      ));
   }

   /**
    * @return MINOR.
    */
   @Override
   public MusicTheory.Quality getQuality() {
      return MusicTheory.Quality.MINOR;
   } 
   
}