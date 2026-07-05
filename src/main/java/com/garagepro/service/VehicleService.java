package com.garagepro.service;

import com.garagepro.entity.Vehicle;
import java.util.List;

public interface VehicleService {

    Vehicle saveVehicle(Vehicle vehicle);

    List<Vehicle> getVehiclesByCustomer(Long customerId);

    Vehicle getVehicleById(Long id);  
}