import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String[] options = {"Add expense", "View expenses", "View total spending", "Exit"};

        System.out.println("Welcome to Expense Tracker! \n");

        for (int optionPosition = 0; optionPosition < options.length; optionPosition++) {
            System.out.println((optionPosition + 1) + ". " + options[optionPosition]);
        }

        System.out.println("\nPlease select an option:");

        String inputChoice = scanner.nextLine();

        switch (inputChoice) {
            case "1":
                inputChoice = "0";
                break;
            case "2":
                inputChoice = "1";
                break;
            case "3":
                inputChoice = "2";
                break;
            case "4":
                inputChoice = "3";
                break;
            default:
                System.out.println("Try again.");
                break;
        }

        System.out.println("You have selected: " + options[Integer.parseInt(inputChoice)]);

        scanner.close();

    }
}
