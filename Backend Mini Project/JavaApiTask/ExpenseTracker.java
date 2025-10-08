import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

class Expense {
    double amount;
    String category;
    String date;

    Expense(double amount, String category, String date) {
        this.amount = amount;
        this.category = category;
        this.date = date;
    }

    public String toString() {
        return String.format("Amount: %.2f, Category: %s, Date: %s", amount, category, date);
    }
}

public class ExpenseTracker {
    public static void main(String[] args) {
        ArrayList<Expense> expenses = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\nExpense Tracker Menu:");
            System.out.println("1. Add Expense");
            System.out.println("2. List All Expenses");
            System.out.println("3. Show Total Spent Per Category");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();
            sc.nextLine();
            if (choice == 1) {
                System.out.print("Enter amount: ");
                double amount = sc.nextDouble();
                sc.nextLine();
                System.out.print("Enter category: ");
                String category = sc.nextLine();
                System.out.print("Enter date (YYYY-MM-DD): ");
                String date = sc.nextLine();
                expenses.add(new Expense(amount, category, date));
                System.out.println("Expense added.");
            } else if (choice == 2) {
                System.out.println("\nAll Expenses:");
                for (Expense e : expenses) {
                    System.out.println(e);
                }
            } else if (choice == 3) {
                HashMap<String, Double> totals = new HashMap<>();
                for (Expense e : expenses) {
                    totals.put(e.category, totals.getOrDefault(e.category, 0.0) + e.amount);
                }
                System.out.println("\nTotal Spent Per Category:");
                for (String cat : totals.keySet()) {
                    System.out.printf("%s: %.2f\n", cat, totals.get(cat));
                }
            } else if (choice == 4) {
                System.out.println("Exiting...");
                break;
            } else {
                System.out.println("Invalid option. Try again.");
            }
        }
        sc.close();
    }
}
