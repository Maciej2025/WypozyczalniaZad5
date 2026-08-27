package org.example;

public abstract class Vehicle {


    private int id;
    private String brand;
    private String model;
    private int year;
    private double price;
    private boolean rented;

    public abstract Vehicle copy();


    public Vehicle(int id, String brand, String model, int year, double price, boolean rented){
        this.id = id;
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.price = price;
        this.rented = rented;
    }

    public void setId(int id) {
        this.id = id;
    }
    private void setBrand(String brand) {
        this.brand = brand;
    }
    private void setModel(String model) {
        this.model = model;
    }
    private void setYear(int year) {
        this.year = year;
    }
    public void setPrice(double price) {
        this.price = price;
    }
    public void setRented(boolean rented) {
        this.rented = rented;
    }

    public boolean isRented() {
        return rented;
    }
    public double getPrice() {
        return price;
    }
    public int getYear() {
        return year;
    }
    public String getModel() {
        return model;
    }
    public String getBrand() {
        return brand;
    }
    public int getId() {
        return id;
    }

    public String toCSV(){

        return id + ";" +  brand +  ";" +  model +  ";" +  year +  ";" +  price +  ";" +  rented;

    }
    @Override
    public String toString(){
        return ", id: " + id + ", brand: " +  brand +  ", model: " +  model +  ", year: " +  year +  ", price: " +  price +  ", rented: " +  rented;
    }


}
