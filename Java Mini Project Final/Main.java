import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ExpenseManager obj = new ExpenseManager();

        int ch;

        do {
            System.out.println("\n==== MENU ====");
            System.out.println("1 Add");
            System.out.println("2 View");
            System.out.println("3 Delete");
            System.out.println("4 Total");
            System.out.println("5 Category Summary");
            System.out.println("6 Payment Summary");
            System.out.println("7 Monthly Filter");
            System.out.println("8 Highest Expense");
            System.out.println("9 Exit");

            System.out.print("Enter choice: ");
            ch = sc.nextInt();
            sc.nextLine();

            if (ch == 1) {
                System.out.print("Amount: ");
                double a = sc.nextDouble();
                sc.nextLine();

                System.out.print("Category: ");
                String c = sc.nextLine();

                System.out.print("Date (dd-MM-yyyy): ");
                String d = sc.nextLine();

                System.out.print("Payment: ");
                String m = sc.nextLine();

                obj.addExpense(a, c, d, m);
            }
            else if (ch == 2) obj.viewExpenses();
            else if (ch == 3) {
                obj.viewExpenses();
                System.out.print("Index: ");
                obj.deleteExpense(sc.nextInt());
            }
            else if (ch == 4) obj.total();
            else if (ch == 5) obj.categoryWiseTotal();
            else if (ch == 6) obj.paymentSummary();
            else if (ch == 7) {
                System.out.print("Enter MM-yyyy: ");
                obj.monthlyFilter(sc.nextLine());
            }
            else if (ch == 8) obj.highestExpense();

        } while (ch != 9);

        sc.close();
    }
}