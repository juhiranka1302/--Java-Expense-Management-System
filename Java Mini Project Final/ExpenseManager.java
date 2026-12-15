import java.util.*;
import java.io.*;

class ExpenseManager {

    ArrayList<Expense> list = new ArrayList<>();

    ExpenseManager() {
        loadFromFile();
    }

    // ADD
    void addExpense(double amount, String category, String date, String method) {
        list.add(new Expense(amount, category, date, method));
        saveToFile();
        System.out.println("Expense Added");
    }

    // VIEW
    void viewExpenses() {
        if (list.size() == 0) {
            System.out.println("No data");
            return;
        }

        for (int i = 0; i < list.size(); i++) {
            Expense e = list.get(i);
            System.out.println((i+1) + ". " + e.amount + " " + e.category + " " + e.date + " " + e.paymentMethod);
        }
    }

    // DELETE
    void deleteExpense(int index) {
        if (index < 1 || index > list.size()) {
            System.out.println("Invalid index");
            return;
        }

        list.remove(index - 1);
        saveToFile();
        System.out.println("Deleted");
    }

    // TOTAL
    void total() {
        double sum = 0;
        for (Expense e : list) {
            sum += e.amount;
        }
        System.out.println("Total = " + sum);
    }

    // CATEGORY SUMMARY
    void categoryWiseTotal() {
        double food = 0, drinks = 0, other = 0;

        for (Expense e : list) {
            if (e.category.equalsIgnoreCase("food")) food += e.amount;
            else if (e.category.equalsIgnoreCase("drinks")) drinks += e.amount;
            else other += e.amount;
        }

        System.out.println("Food = " + food);
        System.out.println("Drinks = " + drinks);
        System.out.println("Other = " + other);
    }

    // PAYMENT SUMMARY
    void paymentSummary() {
        double cash = 0, upi = 0, bank = 0;

        for (Expense e : list) {
            if (e.paymentMethod.equalsIgnoreCase("cash")) cash += e.amount;
            else if (e.paymentMethod.equalsIgnoreCase("upi")) upi += e.amount;
            else if (e.paymentMethod.equalsIgnoreCase("bank")) bank += e.amount;
        }

        System.out.println("Cash = " + cash);
        System.out.println("UPI = " + upi);
        System.out.println("Bank = " + bank);
    }

    // MONTHLY FILTER
    void monthlyFilter(String monthYear) {
        boolean found = false;

        for (Expense e : list) {
            if (e.date.contains(monthYear)) {
                System.out.println(e.amount + " " + e.category + " " + e.date + " " + e.paymentMethod);
                found = true;
            }
        }

        if (!found) System.out.println("No data for this month");
    }

    // HIGHEST EXPENSE
    void highestExpense() {
        if (list.size() == 0) {
            System.out.println("No data");
            return;
        }

        Expense max = list.get(0);

        for (Expense e : list) {
            if (e.amount > max.amount) {
                max = e;
            }
        }

        System.out.println("Highest Expense:");
        System.out.println(max.amount + " " + max.category + " " + max.date + " " + max.paymentMethod);
    }

    // SAVE
    void saveToFile() {
        try {
            FileWriter fw = new FileWriter("data.txt");

            for (Expense e : list) {
                fw.write(e.amount + "," + e.category + "," + e.date + "," + e.paymentMethod + "\n");
            }

            fw.close();
        } catch (Exception e) {
            System.out.println("Error saving file");
        }
    }

    // LOAD
    void loadFromFile() {
        try {
            File file = new File("data.txt");
            if (!file.exists()) return;

            Scanner sc = new Scanner(file);

            while (sc.hasNextLine()) {
                String[] p = sc.nextLine().split(",");

                double amt = Double.parseDouble(p[0]);
                String cat = p[1];
                String date = p[2];
                String method = p[3];

                list.add(new Expense(amt, cat, date, method));
            }

            sc.close();
        } catch (Exception e) {
            System.out.println("Error loading file");
        }
    }
}