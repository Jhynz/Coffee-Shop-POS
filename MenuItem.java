import java.util.*;

//ABSTRACTION
// Interface for discount logic
interface Discountable {
    double applyDiscount(double price);
}

// ABSTRACTION
// Abstract base class for all items
public abstract class MenuItem {

    // ENCAPSULATION
    // Private variables to protect the data
    private String name;
    private double basePrice;

    public MenuItem(String name, double basePrice) {
        this.name = name;
        this.basePrice = basePrice;
    }

    public String getName() {
        return name;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public abstract String getCategory();

    public abstract double calculateFinalPrice();
}

// INHERITANCE
// Coffee inherits from MenuItem
class Coffee extends MenuItem implements Discountable {
    private String size;

    public Coffee(String name, double basePrice, String size) {
        super(name, basePrice); // Pass data to parent constructor
        this.size = size;
    }

    @Override
    public String getCategory() {
        return "Coffee (" + size + ")";
    }

    // POLYMORPHISM
    // Unique price calculation for Coffee
    @Override
    public double calculateFinalPrice() {
        double multiplier = size.equalsIgnoreCase("Large") ? 1.5 : 1.0;
        return applyDiscount(getBasePrice() * multiplier);
    }

    @Override
    public double applyDiscount(double price) {
        return price * 0.95; // 5% discount
    }
}

// INHERITANCE
// Pastry inherits from MenuItem
class Pastry extends MenuItem {
    public Pastry(String name, double basePrice) {
        super(name, basePrice);
    }

    @Override
    public String getCategory() {
        return "Pastry";
    }

    @Override
    public double calculateFinalPrice() {
        return getBasePrice();
    }
}