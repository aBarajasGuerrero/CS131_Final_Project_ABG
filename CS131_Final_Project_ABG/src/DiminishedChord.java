import java.util.List;

public class DiminishedChord extends Chord{

   private static final List<Integer> INTERVALS = List.of(0, 3, 6);

   /**
    * Creates a diminished chord using specified root note.
    * @param root
    */
   public DiminishedChord(String root) {
      super(root, MusicTheory.calculatePitches(
         MusicTheory.getPitchClass(root), INTERVALS
      ));
   }

   /**
    * @return DIMINISHED
    */
   @Override
   public MusicTheory.Quality getQuality() {
      return MusicTheory.Quality.DIMINISHED;
   }
}