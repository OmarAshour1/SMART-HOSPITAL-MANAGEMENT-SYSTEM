
package model.Core;

import model.Enums.MedicationStatus;
import model.Exceptions.ValidationException;

import java.util.ArrayList;

public class Medication implements Priceable {

    private String name;
    private String category;
    private int stock;
    private int reorderLevel;
    private double unitPrice;
    private MedicationStatus status;

    public Medication(String name, String category,
                      int stock, int reorderLevel, double unitPrice) {

        ArrayList<String> errors = new ArrayList<>();

        if (name == null || name.trim().isEmpty())
            errors.add("Name");

        if (category == null || category.trim().isEmpty())
            errors.add("Category");

        if (stock < 0)
            errors.add("Stock");

        if (reorderLevel < 0)
            errors.add("Reorder Level");

        if (!Double.isFinite(unitPrice) || unitPrice <= 0)
            errors.add("Unit Price");

        if (!errors.isEmpty())
            throw new ValidationException(errors);

        this.name = name.trim();
        this.category = category.trim();
        this.stock = stock;
        this.reorderLevel = reorderLevel;
        this.unitPrice = unitPrice;

        updateStatus();
    }

    // Getters

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public int getStock() {
        return stock;
    }

    public int getReorderLevel() {
        return reorderLevel;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public MedicationStatus getStatus() {
        return status;
    }

    // Update Status

    private void updateStatus() {
        if (stock == 0)
            status = MedicationStatus.OUT_OF_STOCK;

        else if (stock <= reorderLevel)
            status = MedicationStatus.LOW_STOCK;

        else
            status = MedicationStatus.IN_STOCK;
    }

    // Setters

    public boolean setName(String name) {
        if (name == null || name.trim().isEmpty())
            return false;

        this.name = name.trim();
        return true;
    }

    public boolean setCategory(String category) {
        if (category == null || category.trim().isEmpty())
            return false;

        this.category = category.trim();
        return true;
    }

    public boolean setUnitPrice(double unitPrice) {
        if (!Double.isFinite(unitPrice) || unitPrice <= 0)
            return false;

        this.unitPrice = unitPrice;
        return true;
    }

    public boolean setReorderLevel(int reorderLevel) {
        if (reorderLevel < 0)
            return false;

        this.reorderLevel = reorderLevel;
        updateStatus();
        return true;
    }

    // Stock Management

    public boolean addQuantity(int quantity) {
        if (quantity <= 0 ||
                quantity > Integer.MAX_VALUE - stock)
            return false;

        stock += quantity;
        updateStatus();

        return true;
    }

    public boolean checkAvailability(int quantity) {
        return quantity > 0 && quantity <= stock;
    }

    public boolean costStock(int quantity) {
        if (!checkAvailability(quantity))
            return false;

        stock -= quantity;
        updateStatus();

        return true;
    }

    @Override
    public double cost(int quantity) {
        if (quantity <= 0 || !checkAvailability(quantity))
            return -1;

        return quantity * unitPrice;
    }
}
