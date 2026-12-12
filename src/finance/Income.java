package finance;
import java.time.LocalDate;

public class Income {
    private double amount;
    private String source;
    private LocalDate date;
    private String description;

    public Income(double amount, String source, LocalDate date, String description) {
        if (!Double.isFinite(amount) || amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than 0.");
        }
        if (source == null || source.isBlank()) {
            throw new IllegalArgumentException("Source must not be empty.");
        }
        if (date == null) {
            throw new IllegalArgumentException("Date must not be empty.");
        }
        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("Description must not be empty.");
        }
        this.amount = amount;
        this.source = source;
        this.date = date;
        this.description = description;
    }
    public double getAmount() {
        return amount;
    }
    public String getSource() {
        return source;
    }
    public LocalDate getDate() {
        return date;
    }
    public String getDescription() {
        return description;
    }

    public void setAmount(double amount) {
        if (!Double.isFinite(amount) || amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than 0.");
        }
        this.amount = amount;
    }
    public void setSource(String source) {
        if (source == null || source.isBlank()) {
            throw new IllegalArgumentException("Source must not be empty.");
        }
        this.source = source;
    }

    public void setDescription(String description) {
        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("Description must not be empty.");
        }
        this.description = description;
    }
    @Override
    public String toString() {
        return "Income{" +
                "amount=" + amount +
                ", source='" + source + '\'' +
                ", date=" + date +
                ", description='" + description + '\'' +
                '}';

    }
}
