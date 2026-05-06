package com.expensetracker;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

/**
 * Entry point for the Personal Expense Tracker.
 * Provides a full console menu integrating all features across Week 01, 02, and 03.
 *
 *  Menu structure:
 *    1. Add Expense
 *    2. View All Expenses
 *    3. Modify Expense
 *    4. Delete Expense
 *    5. Set Budget
 *    6. View Budget Status
 *    7. Export Text Reports
 *    8. View Category Chart (ASCII)     ← Week 03
 *    9. Export CSV                      ← Week 03
 *    0. Exit
 */
public class Main {

    private static final Scanner sc = new Scanner(System.in);
    private static final ExpenseManager manager = new ExpenseManager();

    public static void main(String[] args) {
        printBanner();
        boolean running = true;
        while (running) {
            printMenu();
            String choice = sc.nextLine().trim();
            switch (choice) {
                case "1"  -> addExpense();
                case "2"  -> manager.viewAllExpenses();
                case "3"  -> modifyExpense();
                case "4"  -> deleteExpense();
                case "5"  -> setBudgetMenu();
                case "6"  -> manager.viewBudgetStatus();
                case "7"  -> exportReportsMenu();
                case "8"  -> showChartMenu();
                case "9"  -> exportCsvMenu();
                case "0"  -> { System.out.println("\n  Goodbye! Keep tracking your expenses. 👋\n"); running = false; }
                default   -> System.out.println("\n  ✘ Invalid option. Please enter a number from the menu.");
            }
        }
        sc.close();
    }

    // ── Menu Screens ──────────────────────────────────────────────────────────

    private static void printBanner() {
        System.out.println("""
                
                ╔══════════════════════════════════════════════════════╗
                ║         PERSONAL EXPENSE TRACKER  v3.0              ║
                ║         Core Java Internship — Week 03               ║
                ║         Kalidharan K K M                             ║
                ╚══════════════════════════════════════════════════════╝
                """);
    }

    private static void printMenu() {
        System.out.println("""
                
                ┌─────────────────────────────────────────┐
                │               MAIN MENU                 │
                ├─────────────────────────────────────────┤
                │  1. Add Expense                         │
                │  2. View All Expenses                   │
                │  3. Modify Expense                      │
                │  4. Delete Expense                      │
                │  5. Set Budget                          │
                │  6. View Budget Status                  │
                │  7. Export Text Reports                 │
                │  8. View Category Chart (ASCII)         │
                │  9. Export CSV                          │
                │  0. Exit                                │
                └─────────────────────────────────────────┘
                  Enter option:""");
        System.out.print(" ");
    }

    // ── Feature Handlers ──────────────────────────────────────────────────────

    private static void addExpense() {
        System.out.println("\n  ── ADD EXPENSE ──");
        LocalDate date = promptDate("  Date (YYYY-MM-DD) [Enter for today]: ", true);
        System.out.print("  Category       : "); String category    = sc.nextLine().trim();
        System.out.print("  Description    : "); String description  = sc.nextLine().trim();
        double amount = promptAmount("  Amount (Rs.)   : ");
        manager.addExpense(date, category, description, amount);
    }

    private static void modifyExpense() {
        System.out.println("\n  ── MODIFY EXPENSE ──");
        manager.viewAllExpenses();
        System.out.print("\n  Enter ID to modify: ");
        int id = Integer.parseInt(sc.nextLine().trim());
        LocalDate date = promptDate("  New Date (YYYY-MM-DD) [Enter for today]: ", true);
        System.out.print("  New Category    : "); String category    = sc.nextLine().trim();
        System.out.print("  New Description : "); String description  = sc.nextLine().trim();
        double amount = promptAmount("  New Amount (Rs.): ");
        manager.modifyExpense(id, date, category, description, amount);
    }

    private static void deleteExpense() {
        System.out.println("\n  ── DELETE EXPENSE ──");
        manager.viewAllExpenses();
        System.out.print("\n  Enter ID to delete: ");
        int id = Integer.parseInt(sc.nextLine().trim());
        System.out.print("  Confirm delete ID " + id + "? (y/n): ");
        if ("y".equalsIgnoreCase(sc.nextLine().trim())) {
            manager.deleteExpense(id);
        } else {
            System.out.println("  Deletion cancelled.");
        }
    }

    private static void setBudgetMenu() {
        System.out.println("""
                
                  ── SET BUDGET ──
                  1. Set Monthly Overall Budget
                  2. Set Category Budget
                  Enter option:""");
        System.out.print(" ");
        String choice = sc.nextLine().trim();
        if ("1".equals(choice)) {
            double amt = promptAmount("  Monthly Budget (Rs.): ");
            manager.setMonthlyBudget(amt);
        } else if ("2".equals(choice)) {
            System.out.print("  Category : "); String cat = sc.nextLine().trim();
            double amt = promptAmount("  Budget (Rs.): ");
            manager.setCategoryBudget(cat, amt);
        }
    }

    private static void exportReportsMenu() {
        System.out.println("""
                
                  ── EXPORT TEXT REPORTS ──
                  1. Monthly Report
                  2. Category Report
                  3. Full Summary Report
                  Enter option:""");
        System.out.print(" ");
        String choice = sc.nextLine().trim();
        switch (choice) {
            case "1" -> {
                int[] ym = promptYearMonth();
                manager.exportMonthlyReport(ym[0], ym[1]);
            }
            case "2" -> {
                System.out.print("  Category: "); String cat = sc.nextLine().trim();
                manager.exportCategoryReport(cat);
            }
            case "3" -> manager.exportFullSummaryReport();
            default  -> System.out.println("  Invalid option.");
        }
    }

    private static void showChartMenu() {
        System.out.println("\n  ── CATEGORY CHART ──");
        int[] ym = promptYearMonth();
        manager.showCategoryChart(ym[0], ym[1]);
    }

    private static void exportCsvMenu() {
        System.out.println("""
                
                  ── EXPORT CSV ──
                  1. Monthly CSV
                  2. Category CSV
                  3. Full Data CSV
                  Enter option:""");
        System.out.print(" ");
        String choice = sc.nextLine().trim();
        switch (choice) {
            case "1" -> {
                int[] ym = promptYearMonth();
                manager.exportMonthlyCsv(ym[0], ym[1]);
            }
            case "2" -> {
                System.out.print("  Category: "); String cat = sc.nextLine().trim();
                manager.exportCategoryCsv(cat);
            }
            case "3" -> manager.exportFullCsv();
            default  -> System.out.println("  Invalid option.");
        }
    }

    // ── Input Helpers ─────────────────────────────────────────────────────────

    private static LocalDate promptDate(String prompt, boolean allowToday) {
        System.out.print(prompt);
        String input = sc.nextLine().trim();
        if (allowToday && input.isEmpty()) return LocalDate.now();
        try {
            return LocalDate.parse(input);
        } catch (DateTimeParseException e) {
            System.out.println("  Invalid date format. Using today's date.");
            return LocalDate.now();
        }
    }

    private static double promptAmount(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double val = Double.parseDouble(sc.nextLine().trim());
                if (val > 0) return val;
                System.out.println("  Amount must be greater than zero.");
            } catch (NumberFormatException e) {
                System.out.println("  Invalid amount. Please enter a number.");
            }
        }
    }

    private static int[] promptYearMonth() {
        System.out.print("  Year  (e.g. 2026): ");
        int year  = Integer.parseInt(sc.nextLine().trim());
        System.out.print("  Month (1-12)     : ");
        int month = Integer.parseInt(sc.nextLine().trim());
        return new int[]{year, month};
    }
}
