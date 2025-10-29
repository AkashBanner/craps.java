/*
How do you play Craps?
Two players roll two dice. Higher total wins. If both totals match, they roll again.

When does a player win?
A player wins when their two-dice total is greater than the opponent’s. If tied, they reroll.

What code would be necessary to code the game?
• Math.random() to simulate dice
• Loop to keep playing
• Variables to store money and bets
• Input to accept bets
• Conditions to compare rolls

Where does DeMorgan's law apply to the logic?
If checking that a roll is not equal to 7 or 11:
!(r == 7 || r == 11) becomes (r != 7 && r != 11)

Truth Table (Who wins)
player > cpu → player wins
cpu > player → cpu wins
player == cpu → reroll

player   cpu   result
 10      7     p
  4      9     c
  8      8     tie
  6      3     p
  2      5     c

Code is player vs computer
*/

import java.util.Scanner;

public class craps {
    public static int rollDie() {
        return (int)(Math.random() * 6) + 1;
    }

    public static int rollTwoDice() {
        return rollDie() + rollDie();
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int money = 100;
        System.out.println("You start with $" + money);

        while (money > 0) {
            System.out.println("How much do you want to bet?");
            int bet = in.nextInt();

            while (bet > money || bet <= 0) {
                System.out.println("Invalid. Enter a valid bet:");
                bet = in.nextInt();
            }

            System.out.println("Press enter to roll.");
            in.nextLine();
            in.nextLine();

            int player = rollTwoDice();
            int comp = rollTwoDice();

            System.out.println("You rolled " + player);
            System.out.println("Computer rolled " + comp);

            if (player > comp) {
                money += bet;
                System.out.println("You win! Now you have $" + money);
            } else if (comp > player) {
                money -= bet;
                System.out.println("You lose. Now you have $" + money);
            } else {
                System.out.println("Tie. Roll again.");
            }

            if (money > 0) {
                System.out.println("Do you want to keep playing? (y/n)");
                String s = in.next();
                if (!s.equalsIgnoreCase("y")) break;
            }
        }

        if (money <= 0) System.out.println("You are out of money.");
        System.out.println("Game over.");
    }
}
