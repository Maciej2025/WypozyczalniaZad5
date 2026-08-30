package org.example;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public class RentalService{
    private final IRentalRepository rentalRepo;

    public RentalService(IRentalRepository rentalRepo){
        this.rentalRepo = rentalRepo;
    }

    public boolean rentVehicle(String userId, String vehicleId) {
        if(rentalRepo.findByVehicleIdAndReturnDateIsNull(vehicleId).isPresent()){
            return false;
        }

        Rental rental = Rental.builder()
                .id(null)
                .userId(userId)
                .vehicleId(vehicleId)
                .rentDateTime(LocalDateTime.now().toString())
                .build();

        rentalRepo.save(rental);
        return true;
    }

    public boolean returnVehicle(String userId){
        List<Rental> rentals = rentalRepo.findAll();
        Rental activeRental = null;

        for(Rental x : rentals){
            if (x.getUserId().equals(userId) && x.isActive()){
                activeRental = x;
                break;
            }
        }

        if(activeRental != null){
            activeRental.setReturnDateTime(LocalDateTime.now().toString());
            rentalRepo.save(activeRental);
            return true;
        }
        return false;
    }
}