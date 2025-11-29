import java.util.Scanner;

public class Menu {
    public void show() {
        Scanner scanner = new Scanner(System.in);
        playLoadingAnimation();
        printMenuWithAnimation();

        System.out.print("Enter your choice: ");
        int choice;
        try {
            choice = scanner.nextInt();
        } catch (Exception e) {
            scanner.nextLine();
            System.out.println("\nInvalid input. Try again.\n");
            show();
            return;
        }

        scanner.nextLine();

        if (choice == 1) {
            Game game = new Game();
            game.start();
        } else if (choice == 2) {
            System.out.println("\nExiting game. Goodbye!");
            System.exit(0);
        } else {
            System.out.println("\nInvalid input! Restarting menu...\n");
            show();
        }
    }

    private void playLoadingAnimation() {
        System.out.print("Loading");
        try {
            for (int i = 0; i < 3; i++) {
                Thread.sleep(500);
                System.out.print(".");
            }
            Thread.sleep(400);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println("\n");
    }

    private void printMenuWithAnimation() {
        String[] lines = {
            "============================================================",
            "|                         =^._.^=                          |",
            "|                  Pawcalypse Adventures                   |",
            "|                                                          |",
            "|           Do you want to play this adventure?            |",
            "|                                                          |",
            "|                     [1] Start Game                       |",
            "|                     [2] Exit                             |",
            "|                                                          |",
            "============================================================"
        };

        for (String line : lines) {
            System.out.println(line);
            try {
                Thread.sleep(180);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}