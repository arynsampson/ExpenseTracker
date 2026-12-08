import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static Scanner scanner = new Scanner(System.in);
    static ArrayList<Expense> expenses = new ArrayList<>();
    static String[] options = {"Add expense", "View expenses", "View total spending", "Exit"};

    public static void main(String[] args) {
        while (true) {
            System.out.println("\nWelcome to Expense Tracker! \n");

            for (int optionPosition = 0; optionPosition < options.length; optionPosition++) {
                System.out.println((optionPosition + 1) + ". " + options[optionPosition]);
            }

            System.out.println("\nPlease select an option:");

            String inputChoice = scanner.nextLine();

            // validate user input
            int selection = validateNumberInput(inputChoice);

            boolean numberIsInRange = numberFallsInRange(selection);

            if (!numberIsInRange) {
                System.out.println("\nInvalid selection. Try again. \n");
                continue;
            }

            // handle user input
            switch (selection) {
                case 1:
                    addExpense();
                    break;
                case 2:
                    viewExpenses();
                    break;
                case 3:
                    viewTotalSpending();
                    break;
                case 4:
                    System.out.println(("Goodbye now."));
                    return;
                default:
                    break;
            }
        }
    }

    public static void addExpense() {
        System.out.println("You have chosen to add an expense. \n");

        System.out.println("Add expense description: ");
        String expenseDescription = scanner.nextLine();

        System.out.println("Add expense amount: ");
        String expenseAmount = scanner.nextLine();

        System.out.println("\nYou added: \n" + expenseDescription + ": " + "R" + expenseAmount);

        // TODO: add validation for expense amount

        // TODO: adjust expenseAmount to display two decimal points

        Expense expense = new Expense(expenseDescription, Double.parseDouble(expenseAmount));
        expenses.add(expense);
    }

    public static void viewExpenses() {
        if (expenses.isEmpty()) {
            System.out.println("Expenses list is empty. Please come back after adding an expense.");
        } else {
            System.out.print("You have chosen to view your expenses. Your expenses are: \n");
            for (Expense expense : expenses) {
                System.out.println(expense.getDescription() + ": " + "R" + expense.getAmount());
            }
        }
    }

    public static void viewTotalSpending() {
        if (expenses.isEmpty()) {
            System.out.println("Expenses list is empty. Please come back after adding an expense.");
        } else {
            double totalExpenses = 0;

            for (Expense expense : expenses) {
                totalExpenses += expense.getAmount();
            }

            System.out.printf("You total spending is: R%.2f%n", totalExpenses);
        }
    }

    public static int validateNumberInput(String input) {
        int selection;

        try {
            selection = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            return 0;
        }

        return selection;
    }

    public static boolean numberFallsInRange(int selection) {
        return selection >= 1 && selection <= options.length;
    }

}
