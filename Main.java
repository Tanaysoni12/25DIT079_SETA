package club.app;
import club.model.BasicMembership;
import club.model.FreezeLimitException;
import club.model.Freezable;
import club.model.InvalidDurationException;
import club.model.Membership;
import club.model.PremiumMembership;
import java.util.Locale;
public class Main {
    public static void main(String[] args) {
        Membership[] members = {
                new BasicMembership("Asha", 3),
                new BasicMembership("Ravi"),
                new PremiumMembership("Meera", 6),
                new PremiumMembership("Karan", 12)
        };
        for (Membership member : members) {
            System.out.println("Created: " + member.receipt());
        }
        try {
            new BasicMembership("Tina", 0);
        } catch (InvalidDurationException e) {
            System.out.println("Rejected: " + e.getMessage());
        }
        String[] freezeNames = {"Meera", "Meera", "Karan", "Asha"};
        int[] freezeDays = {20, 15, 30, 10};
        for (int i = 0; i < freezeNames.length; i++) {
            Membership member = findMember(members, freezeNames[i]);
            if (member instanceof Freezable) {
                Freezable freezable = (Freezable) member;
                try {
                    freezable.freeze(freezeDays[i]);
                    System.out.println(member.getName() + ": frozen "
                            + freezable.getFrozenDays() + " day(s)");
                } catch (FreezeLimitException e) {
                    System.out.println(member.getName() + ": " + e.getMessage());
                }
            } else {
                System.out.println(member.getName() + ": freezing not available for "
                        + member.type());
            }
        }
        double totalFees = 0;
        for (Membership member : members) {
            totalFees += member.totalFee();
        }
        System.out.println("Memberships created: " + Membership.getCreated());
        System.out.printf(Locale.US, "Total fees: Rs. %.2f%n", totalFees);
    }
    private static Membership findMember(Membership[] members, String name) {
        for (Membership member : members) {
            if (member.getName().equals(name)) {
                return member;
            }
        }
        throw new IllegalArgumentException("Unknown member: " + name);
    }
}
