package club.model;
import java.util.Locale;
public abstract class Membership {
    private static int created;

    private final String id;
    private final String name;
    private final int months;

    protected Membership(String name, int months) {
        if (months < 1 || months > 24) {
            throw new InvalidDurationException(months);
        }

        this.name = name;
        this.months = months;
        this.id = String.format(Locale.ROOT, "FC%03d", ++created);
    }

    protected Membership(String name) {
        this(name, 1);
    }

    public final String getId() {
        return id;
    }
    public final String getName() {
        return name;
    }
    public final int getMonths() {
        return months;
    }
    public abstract String type();
    protected abstract double monthlyFee();
    public double totalFee() {
        return monthlyFee() * months;
    }

    public String receipt() {
        return String.format(Locale.US,"%s %s %s %d month(s) Rs. %.2f",id,name,type(),months,totalFee());
    }

    public static int getCreated() {
        return created;
    }
}
