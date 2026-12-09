import java.util.List;

public class MajorChord extends Chord {
    private static final List<Integer> INTERVALS = List.of(0, 4, 7);

    /**
     * Creates major chord using specified root note.
     * @param root
     */
    public MajorChord(String root) {
        super(root, MusicTheory.calculatePitches(
            MusicTheory.getPitchClass(root), INTERVALS
        ));
    }

    /**
     * MajorChord implementation
     * @return MAJOR.
     */
    @Override
    public MusicTheory.Quality getQuality() {
        return MusicTheory.Quality.MAJOR;
    }
}