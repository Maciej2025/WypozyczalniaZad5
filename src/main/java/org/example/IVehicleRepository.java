package org.example;
import java.util.List;

public interface IVehicleRepository{

    boolean rentVehicle(int id);
    boolean returnVehicle(int id);

    List<Vehicle> getVehicles();

    void save();
    void load();

    void add(Vehicle vehicle);
    boolean remove(int id);
    Vehicle getVehicle(int id);
}