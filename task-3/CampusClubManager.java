import java.util.ArrayList;
import java.util.List;

// Base class
abstract class Member {
    private String name;
    private String memberId;

    public Member(String name, String memberId) {
        this.name = name;
        this.memberId = memberId;
    }

    public String getName() {
        return name;
    }

    public String getMemberId() {
        return memberId;
    }

    public abstract String getRole();
    public abstract String getResponsibilities();
    public abstract boolean canApproveBudget();

    public void printSummary() {
        System.out.printf("%-8s | %-15s | %-12s | Approve Budget: %-3s | %s%n",
                memberId, name, getRole(), (canApproveBudget() ? "Yes" : "No"), getResponsibilities());
    }
}

// Subclass 1: President
class President extends Member {
    public President(String name, String memberId) {
        super(name, memberId);
    }

    @Override
    public String getRole() {
        return "President";
    }

    @Override
    public String getResponsibilities() {
        return "Leads meetings, oversees events, and represents the club.";
    }

    @Override
    public boolean canApproveBudget() {
        return true;
    }

    public void callMeeting(String topic) {
        System.out.println(getName() + " (President) called a meeting about: " + topic);
    }
}

// Subclass 2: Treasurer
class Treasurer extends Member {
    private double clubFunds;

    public Treasurer(String name, String memberId, double initialFunds) {
        super(name, memberId);
        this.clubFunds = initialFunds;
    }

    @Override
    public String getRole() {
        return "Treasurer";
    }

    @Override
    public String getResponsibilities() {
        return "Manages club budget (Current funds: $" + String.format("%.2f", clubFunds) + ").";
    }

    @Override
    public boolean canApproveBudget() {
        return true;
    }

    public void recordExpense(double amount, String reason) {
        if (amount <= clubFunds) {
            clubFunds -= amount;
            System.out.println(getName() + " (Treasurer) approved $" + amount + " for " + reason + ".");
        } else {
            System.out.println("Insufficient funds for: " + reason);
        }
    }
}

// Subclass 3: Volunteer
class Volunteer extends Member {
    private int hoursLogged;

    public Volunteer(String name, String memberId, int hoursLogged) {
        super(name, memberId);
        this.hoursLogged = hoursLogged;
    }

    @Override
    public String getRole() {
        return "Volunteer";
    }

    @Override
    public String getResponsibilities() {
        return "Assists with event setup and outreach (" + hoursLogged + " hrs logged).";
    }

    @Override
    public boolean canApproveBudget() {
        return false;
    }
}

// Main class
public class CampusClubManager {
    public static void main(String[] args) {
        List<Member> clubMembers = new ArrayList<>();

        President president = new President("Aarav", "CLB-01");
        Treasurer treasurer = new Treasurer("Priya", "CLB-02", 1500.00);
        Volunteer volunteer1 = new Volunteer("Rohan", "CLB-03", 12);
        Volunteer volunteer2 = new Volunteer("Sneha", "CLB-04", 8);

        clubMembers.add(president);
        clubMembers.add(treasurer);
        clubMembers.add(volunteer1);
        clubMembers.add(volunteer2);

        // Print a clean summary of all club members and their roles
        System.out.println("=== Campus Club Member Summary ===");
        System.out.printf("%-8s | %-15s | %-12s | %-19s | %s%n",
                "ID", "Name", "Role", "Budget Permission", "Responsibilities");
        System.out.println("-".repeat(105));

        for (Member member : clubMembers) {
            member.printSummary();
        }

        // Demonstrate role-specific actions
        System.out.println("\n=== Role-Specific Actions ===");
        president.callMeeting("Annual Tech Fest Planning");
        treasurer.recordExpense(250.00, "Event Banners & Flyers");
    }
}