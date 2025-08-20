import java.util.Random;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        String choice;
        String computerChoice;
        String[] choices = {"rock", "scissors", "paper"};
        Scanner input = new Scanner(System.in);
        Random rand = new Random();
        boolean playAgain = false;

        do {
            System.out.println("******************************");
            System.out.println("Welcome to Rock Paper Scissors!");
            System.out.println("******************************");
            System.out.print("Please enter your choice(rock , paper, scissors): ");
            choice = input.nextLine().toLowerCase();

            computerChoice = choices[rand.nextInt(choices.length)];
            System.out.println("Computer choice: " + computerChoice);

            if(!choice.equals("rock")  && !choice.equals("paper") && !choice.equals("scissors")) {
                System.out.println("Please enter a valid choice");
            }

            if((choice.equals("rock") && computerChoice.equals("scissors")) ||
                    (choice.equals("scissors") && computerChoice.equals("paper"))
                    || (choice.equals("paper") && computerChoice.equals("rock"))) {
                System.out.println("You win!");
            }else{
                System.out.println("You lost!");
            }

            System.out.print("Do you want to play again? (Yes/No): ");
            String play =  input.nextLine().toLowerCase();
            playAgain = play.equals("yes");

        }while (playAgain);

        input.close();
    }
}