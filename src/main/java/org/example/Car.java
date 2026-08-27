package org.example;

public class Car extends Vehicle {

    public Car(int id, String brand, String model, int year, double price, boolean rented){
        super(id, brand, model, year, price, rented);
    };

    @Override
    public Car copy(){
        return new Car(getId(), getBrand(), getModel(), getYear(), getPrice(), isRented());
    }
    @Override
    public String toCSV() {
        return "CAR;" + super.toCSV();
    }

    @Override
    public String toString(){
        return "Type: Car" + super.toString();
    }
}
