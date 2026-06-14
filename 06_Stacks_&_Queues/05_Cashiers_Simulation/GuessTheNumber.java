import java.util.Random;
import java.util.Scanner;

public class GuessTheNumber {

  public static void main(String[] args) {
    Random rand = new Random();
    int secretNumber = rand.nextInt(30) + 1;
    int guess = 0;
    int numGuesses = 0;

    Scanner scanner = new Scanner(System.in);

    System.out.println("I'm thinking of a number between 0 and 30. Can you guess what it is?");
    while (guess != secretNumber) {
      System.out.print("Enter your guess: ");
      guess = scanner.nextInt();
      numGuesses++;

      if (guess < secretNumber) {
        System.out.println("Too low!");
      } else if (guess > secretNumber) {
        System.out.println("Too high!");
      } else {
        System.out.println("Congratulations! You guessed the number in " + numGuesses + " guesses.");
      }
    }
  }
}
