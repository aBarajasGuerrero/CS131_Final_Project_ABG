import java.util.List;
import java.util.Random;

public class Game {
   
   private int score;
   private int lives;
   
   private final List<Chord> possibleChords;
   private Chord currentChord;
   private final Random random = new Random();
   
   /**
    * Initializes new game with
    * three lives, zero points
    * and a random chord.
    */
   public Game() {
      score = 0;
      lives = 3;
      possibleChords = List.of(
         new MajorChord("C"),
         new MinorChord("D"),
         new MinorChord("E"),
         new MajorChord("F"),
         new MajorChord("G"),
         new MinorChord("A"),
         new DiminishedChord("B")
      );
      startNewRound();
   }

   /**
    * Returns chord for player to guess.
    * @return
    */
   public Chord getCurrentChord() {
      return currentChord;
   }

   /**
    * Generates new chord for the new chord
    * for the next round.
    */
   public void startNewRound() {
      currentChord = generateRandomChord();
   }

   /**
    * Checks player's answer and
    * updates score or remaining lives.
    * @param answer
    * @return
    */
   public boolean submitAnswer(List<Integer> answer) {
      if (isGameOver()) {
         return false;
      }

      boolean correct = currentChord.matches(answer);
      if (correct) {
         score++;
      } else {
         lives--;
      }
      return correct;
   }

   /**
    * Returns current score.
    * @return
    */
   public int getScore() {
      return score;
   }

   /**
    * Returns remaining lives.
    * @return
    */
   public int getLives() {
      return lives;
   }

   /**
    * Checks if player has run out of lives.
    * @return
    */
   public boolean isGameOver() {
      return lives <= 0;
   }
   
   /**
    *  Returns random Chord object from available options.
    * @return
    */
   private Chord generateRandomChord() {
      int index = random.nextInt(possibleChords.size());
      return possibleChords.get(index);
   }
   
   /**
    * Resets score/lives and starts new round.
    */
   public void restart() {
      score = 0;
      lives = 3;
      startNewRound();
   }
}