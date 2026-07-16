package com.vehiclerental;

import vehicledb.Vehicle;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VehicleDAOImpl implements VehicleDAO {

    Connection con = DBConnection.getConnection();

    @Override
    public void addVehicle(Vehicle v) {
        try {
            String sql = "INSERT INTO Vehicle VALUES(?,?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, v.getId());
            ps.setString(2, v.getVehicleName());
            ps.setString(3, v.getType());
            ps.setDouble(4, v.getRentPerDay());
            ps.setInt(5, v.getQuantity());

            int i = ps.executeUpdate();

            if (i > 0)
                System.out.println("Vehicle Added Successfully...");
            else
                System.out.println("Failed to Add Vehicle.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void updateVehicle(Vehicle v) {
        try {
            String sql = "UPDATE Vehicle SET vehicle_name=?, type=?, rent_per_day=?, quantity=? WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, v.getVehicleName());
            ps.setString(2, v.getType());
            ps.setDouble(3, v.getRentPerDay());
            ps.setInt(4, v.getQuantity());
            ps.setInt(5, v.getId());

            int i = ps.executeUpdate();

            if (i > 0)
                System.out.println("Vehicle Updated Successfully...");
            else
                System.out.println("Vehicle Not Found.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void deleteVehicle(int id) {
        try {
            String sql = "DELETE FROM Vehicle WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            int i = ps.executeUpdate();

            if (i > 0)
                System.out.println("Vehicle Deleted Successfully...");
            else
                System.out.println("Vehicle Not Found.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public Vehicle searchVehicle(int id) {

        Vehicle v = null;

        try {
            String sql = "SELECT * FROM Vehicle WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                v = new Vehicle();

                v.setId(rs.getInt("id"));
                v.setVehicleName(rs.getString("vehicle_name"));
                v.setType(rs.getString("type"));
                v.setRentPerDay(rs.getDouble("rent_per_day"));
                v.setQuantity(rs.getInt("quantity"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return v;
    }

    @Override
    public List<Vehicle> displayAllVehicles() {

        List<Vehicle> list = new ArrayList<>();

        try {
            String sql = "SELECT * FROM Vehicle";
            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Vehicle v = new Vehicle();

                v.setId(rs.getInt("id"));
                v.setVehicleName(rs.getString("vehicle_name"));
                v.setType(rs.getString("type"));
                v.setRentPerDay(rs.getDouble("rent_per_day"));
                v.setQuantity(rs.getInt("quantity"));

                list.add(v);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}
