package lk.dp.healthcare.healthcare.model;

import javafx.beans.property.*;

public class ReportsData {
    private final StringProperty date;
    private final StringProperty category;
    private final StringProperty description;
    private final DoubleProperty amount;
    private final IntegerProperty count;
    private final StringProperty status;

    public ReportsData(String date, String category, String description, double amount, int count, String status) {
        this.date = new SimpleStringProperty(date);
        this.category = new SimpleStringProperty(category);
        this.description = new SimpleStringProperty(description);
        this.amount = new SimpleDoubleProperty(amount);
        this.count = new SimpleIntegerProperty(count);
        this.status = new SimpleStringProperty(status);
    }

    // Property getters
    public StringProperty dateProperty() { return date; }
    public StringProperty categoryProperty() { return category; }
    public StringProperty descriptionProperty() { return description; }
    public DoubleProperty amountProperty() { return amount; }
    public IntegerProperty countProperty() { return count; }
    public StringProperty statusProperty() { return status; }

    // Standard getters
    public String getDate() { return date.get(); }
    public String getCategory() { return category.get(); }
    public String getDescription() { return description.get(); }
    public double getAmount() { return amount.get(); }
    public int getCount() { return count.get(); }
    public String getStatus() { return status.get(); }

    // Setters
    public void setDate(String date) { this.date.set(date); }
    public void setCategory(String category) { this.category.set(category); }
    public void setDescription(String description) { this.description.set(description); }
    public void setAmount(double amount) { this.amount.set(amount); }
    public void setCount(int count) { this.count.set(count); }
    public void setStatus(String status) { this.status.set(status); }
}
