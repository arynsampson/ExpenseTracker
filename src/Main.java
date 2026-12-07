import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String[] options = {"Add expense", "View expenses", "View total spending", "Exit"};

        System.out.println("Welcome to Expense Tracker! \n");

        for (int optionPosition = 0; optionPosition < options.length; optionPosition++) {
            System.out.println((optionPosition + 1) + ". " +options[optionPosition]);
        }

        System.out.println("\nPlease select an option:");

        String option = scanner.nextLine();

        System.out.println("You have selected: ");

        System.out.println(options[Integer.parseInt(option)]);

        scanner.close();

    }
}
