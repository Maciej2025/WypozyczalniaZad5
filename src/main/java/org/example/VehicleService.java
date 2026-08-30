package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class VehicleService{
    private final IVehicleRepository vehicleRepo;
    private final IRentalRepository rentalRepo;
    private final VehicleValidator validator;

    public VehicleService(IVehicleRepository vehicleRepo, IRentalRepository rentalRepo, VehicleValidator validator){
        this.vehicleRepo = vehicleRepo;
        this.rentalRepo = rentalRepo;
        this.validator = validator;
    }

    public List<Vehicle> getAvailableVehicles(){
        List<Vehicle> allVehicles = vehicleRepo.findAll();
        List<Vehicle> available = new ArrayList<>();

        for(Vehicle x : allVehicles){
            if(rentalRepo.findByVehicleIdAndReturnDateIsNull(x.getId()).isEmpty()){
                available.add(x);
            }
        }
        return available;
    }

    public List<Vehicle> getAllVehicles(){
        return vehicleRepo.findAll();
    }

    public void addVehicle(Vehicle vehicle) throws IllegalArgumentException {
        validator.validate(vehicle);
        vehicleRepo.save(vehicle);
    }

    public void removeVehicle(String id) throws Exception{
        if(rentalRepo.findByVehicleIdAndReturnDateIsNull(id).isPresent()){
            throw new Exception("Pojazd jest aktualnie wypożyczony");
        }
        vehicleRepo.deleteById(id);
    }
}