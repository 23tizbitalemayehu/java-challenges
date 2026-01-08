public class DungeonGame {
import java.util.Random;
import java.util.Scanner;

    public class DungeonGame {
        public static void main(String[] args) {
            int health = 100;
            Random rand = new Random();
            Scanner sc = new Scanner(System.in);

            for (int room = 1; room <= 5; room++) {
                System.out.println("\nEntering room " + room + "...");
                int event = rand.nextInt(3) + 1; // Random event: 1-3

                switch (event) {
                    case 1 -> { // Trap
                        health -= 20;
                        System.out.println("A trap sprung! Health is now " + health);
                    }
                    case 2 -> { // Healing potion
                        health += 15;
                        if (health > 100) health = 100;
                        System.out.println("You found a healing potion! Health is now " + health);
                    }
                    case 3 -> { // Monster
                        int monsterNumber = rand.nextInt(5) + 1;
                        int guess;
                        do {
                            System.out.print("A monster appears! Guess a number (1-5) to defeat it: ");
                            guess = sc.nextInt();
                            if (guess != monsterNumber) System.out.println("Wrong! Try again.");
                        } while (guess != monsterNumber);
                        System.out.println("You defeated the monster!");
                    }
                }

                if (health <= 0) {
                    System.out.println("You have been defeated in room " + room + ".");
                    break;
                }
            }

            if (health > 0) {
                System.out.println("You cleared the dungeon! Victorious with " + health + " health!");
            }
        }
    }

}
