import java.util.Scanner;
public class treasure {
    public static void main(String[] args) {
        int health = 100;
        int coins = 0;
        boolean gameover = false;
        Scanner sc = new Scanner(System.in);
        System.out.println("---✨WELCOME TO TREASURE HUNT✨--");
        System.out.println("Health🎁" + health);
        System.out.println("Coins👏" + coins);
        while (!gameover) {
            System.out.println("✔1.Fight a monster (-20 health,+10 coins");
            System.out.println("✔2.Search a treasure (-10 health,+20 coins)");
            System.out.println("✔3.Rest (+15 health,-5 coins)");
            System.out.println("✔4.Check status");
            System.out.println("✔5.Quit");
            System.out.println("✔Enter the choice(1-5):");
            int choice = sc.nextInt();
            if (choice == 1) {
                health = health - 20;
                coins = coins + 10;
            } else if (choice == 2) {
                health = health - 10;
                coins = coins + 10;
            } else if (choice == 3) {
                health = health + 15;
                coins = coins - 5;
            } else if (choice == 4) {
                health = health;
                coins = coins;
            } else if (choice == 5) {
                System.out.println("Quit😢");
                gameover = true;
            } else {
                System.out.println("Invalid choice🤷‍♂️");
            }

            if (coins >= 100) {
                System.out.println(" YOU WIN🎂✔");
            } else {
                System.out.println("YOU LOSE🤦‍♀️");
            }
        }
    }
}


