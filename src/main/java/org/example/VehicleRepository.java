package org.example;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class VehicleRepository implements IVehicleRepository{

    private List<Vehicle> listaPojazdow = new ArrayList<>();
    private final String nazwa_pliku = "vehicles.csv";

    public VehicleRepository(){
        load();
    }

    @Override
    public boolean rentVehicle(int id){
        for (Vehicle x : listaPojazdow){
            if (x.getId() == id && x.isRented() == false){
                x.setRented(true);
                save();
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean returnVehicle(int id){
        for (Vehicle x : listaPojazdow) {
            if (x.getId() == id && x.isRented() == true) {
                x.setRented(false);
                save();
                return true;
            }
        }
        return false;
    }

    @Override
    public List<Vehicle> getVehicles(){
        List<Vehicle> kopiaListy = new ArrayList<>();
        for (Vehicle x : listaPojazdow){
            kopiaListy.add(x.copy());
        }
        return kopiaListy;
    }



    @Override
    public void add(Vehicle vehicle){
        listaPojazdow.add(vehicle);
        save();
    }

    @Override
    public boolean remove(int id){
        for(int i = 0; i < listaPojazdow.size(); i++){
            Vehicle x = listaPojazdow.get(i);

            if(x.getId() == id){
                listaPojazdow.remove(i);
                save();
                return true;
            }
        }
        return false;
    }

    @Override
    public Vehicle getVehicle(int id){
        for (Vehicle x : listaPojazdow){
            if (x.getId() == id){
                return x.copy();
            }
        }
        return null;
    }


    @Override
    public void save(){
        try (PrintWriter writer = new PrintWriter(new FileWriter(nazwa_pliku))){
            for (Vehicle x : listaPojazdow){
                writer.println(x.toCSV());
            }
        } catch (IOException e){
            System.out.println("Błąd: " + e.getMessage());
        }
    }

    @Override
    public void load() {
        listaPojazdow.clear();
        try(BufferedReader reader = new BufferedReader(new FileReader(nazwa_pliku))){
            String linijka;


            while((linijka = reader.readLine()) != null){

                linijka = linijka.trim().replace("\uFEFF", ""); // naprawa bledu
                if(linijka.isEmpty()){
                    continue;
                }

                String[] wyraz = linijka.split(";");

                String type = wyraz[0];
                int id = Integer.parseInt(wyraz[1]);
                String brand = wyraz[2];
                String model = wyraz[3];
                int year = Integer.parseInt(wyraz[4]);
                double price = Double.parseDouble(wyraz[5]);
                boolean rented = Boolean.parseBoolean(wyraz[6]);

                if("MOTORCYCLE".equals(type)){
                    String kategoriaWString = wyraz[7];
                    MotorcycleCategory MotorEnum = MotorcycleCategory.valueOf(kategoriaWString.toUpperCase());
                    listaPojazdow.add(new Motorcycle(id, brand, model, year, price, rented, MotorEnum));
                } else if("CAR".equals(type)){
                    listaPojazdow.add(new Car(id, brand, model, year, price, rented));
                }

            }
        }catch(Exception e){
            System.out.println("Błąd: " + e.getMessage());
        }
    }
}