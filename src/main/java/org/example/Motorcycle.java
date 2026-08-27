package org.example;

public class Motorcycle extends Vehicle {

    private MotorcycleCategory category;

    public Motorcycle(int id, String brand, String model, int year, double price, boolean rented, MotorcycleCategory category){
        super(id, brand, model, year, price, rented);
        this.category = category;
    }

    public MotorcycleCategory getCategory(){
        return category;
    }

    private void setCategory(MotorcycleCategory category){
        this.category = category;
    }

    @Override
    public String toCSV(){
        return "MOTORCYCLE;" + super.toCSV() + ";" + category.name();
    }

    @Override
    public String toString(){
        return "Type: Motorcycle" + super.toString() + ", category: " + category.name();
    }

    @Override
    public Motorcycle copy(){
        return new Motorcycle(getId(), getBrand(), getModel(), getYear(), getPrice(), isRented(), category);
    }
}