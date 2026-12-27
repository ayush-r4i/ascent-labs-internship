import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Expense {
    private String paidBy;
    private double amount;
    private String description;

    public Expense(String paidBy, double amount, String description) {
        this.paidBy = paidBy;
        this.amount = amount;
        this.description = description;
    }

    public String getPaidBy() {
        return paidBy;
    }

    public double getAmount() {
        return amount;
    }

    public String getDescription() {
        return description;
    }

    @Override
    public String toString() {
        return String.format("%-10s paid Rs.%-8.2f for %s", paidBy, amount, description);
    }
}

class SettlementEntry {
    String name;
    double amount;

    SettlementEntry(String name, double amount) {
        this.name = name;
        this.amount = amount;
    }
}

public class MessBillSplitter {
    private List<String> roommates;
    private List<Expense> expenses;
    private Map<String, Double> balances;

    public MessBillSplitter(List<String> roommates) {
        this.roommates = new ArrayList<>(roommates);
        this.expenses = new ArrayList<>();
        this.balances = new HashMap<>();

        for (String person : roommates) {
            balances.put(person, 0.0);
        }
    }

    public void addExpense(String paidBy, double amount, String description) {
        if (!balances.containsKey(paidBy)) {
            System.out.println("Unknown roommate: " + paidBy);
            return;
        }

        expenses.add(new Expense(paidBy, amount, description));

        double splitAmount = amount / roommates.size();
        for (String person : roommates) {
            double current = balances.get(person);
            if (person.equals(paidBy)) {
                balances.put(person, current + (amount - splitAmount));
            } else {
                balances.put(person, current - splitAmount);
            }
        }
    }

    public void printSummary() {
        System.out.println("=== Logged Expenses ===");
        double total = 0;
        for (Expense e : expenses) {
            System.out.println(e);
            total += e.getAmount();
        }
        System.out.printf("Total Mess Bill: Rs.%.2f (Rs.%.2f per person)%n%n", total, total / roommates.size());

        System.out.println("=== Net Balances ===");
        for (Map.Entry<String, Double> entry : balances.entrySet()) {
            double val = entry.getValue();
            if (val > 0.01) {
                System.out.printf("%-10s should receive Rs.%.2f%n", entry.getKey(), val);
            } else if (val < -0.01) {
                System.out.printf("%-10s owes           Rs.%.2f%n", entry.getKey(), Math.abs(val));
            } else {
                System.out.printf("%-10s is settled up%n", entry.getKey());
            }
        }

        System.out.println("\n=== Who Owes Whom (Settlement Plan) ===");
        settleDebts();
    }

    private void settleDebts() {
        List<SettlementEntry> debtors = new ArrayList<>();
        List<SettlementEntry> creditors = new ArrayList<>();

        for (Map.Entry<String, Double> entry : balances.entrySet()) {
            if (entry.getValue() < -0.01) {
                debtors.add(new SettlementEntry(entry.getKey(), Math.abs(entry.getValue())));
            } else if (entry.getValue() > 0.01) {
                creditors.add(new SettlementEntry(entry.getKey(), entry.getValue()));
            }
        }

        int i = 0, j = 0;
        while (i < debtors.size() && j < creditors.size()) {
            SettlementEntry debtor = debtors.get(i);
            SettlementEntry creditor = creditors.get(j);

            double payment = Math.min(debtor.amount, creditor.amount);
            System.out.printf("%s pays %s: Rs.%.2f%n", debtor.name, creditor.name, payment);

            debtor.amount -= payment;
            creditor.amount -= payment;

            if (debtor.amount < 0.01) i++;
            if (creditor.amount < 0.01) j++;
        }
    }

    public static void main(String[] args) {
        List<String> roommates = List.of("Aarav", "Priya", "Rohan", "Sneha");
        MessBillSplitter splitter = new MessBillSplitter(roommates);

        splitter.addExpense("Aarav", 1200.00, "Weekly Groceries");
        splitter.addExpense("Priya", 600.00, "Gas Cylinder Refill");
        splitter.addExpense("Rohan", 200.00, "Milk & Bread");

        splitter.printSummary();
    }
}