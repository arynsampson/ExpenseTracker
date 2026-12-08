import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String[] options = {"Add expense", "View expenses", "View total spending", "Exit"};

        while (true) {
            System.out.println("Welcome to Expense Tracker! \n");

            for (int optionPosition = 0; optionPosition < options.length; optionPosition++) {
                System.out.println((optionPosition + 1) + ". " + options[optionPosition]);
            }

            System.out.println("\nPlease select an option:");

            String inputChoice = scanner.nextLine();

            // validate user input
            int selection;

            try {
                selection = Integer.parseInt(inputChoice);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number.");
                continue;
            }

            if (selection < 1 || selection > options.length) {
                System.out.println("Invalid selection. Try again.");
                continue;
            }

            // Display selection
            System.out.println("You have selected: " + options[selection - 1]);

            // handle user input
            switch (inputChoice) {
                case "1":
                    break;
                case "2":
                    break;
                case "3":
                    break;
                case "4":
                    System.out.println(("Goodbye now."));
                    return;
                default:
                    System.out.println("Invalid selection. Try again.");
                    break;
            }
        }
    }
}
