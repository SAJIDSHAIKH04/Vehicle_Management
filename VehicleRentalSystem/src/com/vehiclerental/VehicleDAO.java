package com.vehiclerental;

import java.util.List;
import vehicledb.Vehicle;

public interface VehicleDAO {

    void addVehicle(Vehicle v);
    void updateVehicle(Vehicle v);
    void deleteVehicle(int id);
    Vehicle searchVehicle(int id);

    List<Vehicle> displayAllVehicles();

}
