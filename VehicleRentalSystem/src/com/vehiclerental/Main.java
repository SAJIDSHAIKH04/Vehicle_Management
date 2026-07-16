package com.vehiclerental;

import java.util.List;
import java.util.Scanner;

import vehicledb.Vehicle;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        VehicleDAO dao = new VehicleDAOImpl();

        int choice;

        do {
            System.out.println("\n===== Vehicle Rental Management System =====");
            System.out.println("1. Add Vehicle");
            System.out.println("2. Update Vehicle");
            System.out.println("3. Delete Vehicle");
            System.out.println("4. Search Vehicle");
            System.out.println("5. Display All Vehicles");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

            case 1:
                Vehicle v1 = new Vehicle();

                System.out.print("Enter Vehicle ID: ");
                v1.setId(sc.nextInt());
                sc.nextLine();

                System.out.print("Enter Vehicle Name: ");
                v1.setVehicleName(sc.nextLine());

                System.out.print("Enter Type: ");
                v1.setType(sc.nextLine());

                System.out.print("Enter Rent Per Day: ");
                v1.setRentPerDay(sc.nextDouble());

                System.out.print("Enter Quantity: ");
                v1.setQuantity(sc.nextInt());

                dao.addVehicle(v1);
                break;

            case 2:
                Vehicle v2 = new Vehicle();

                System.out.print("Enter Vehicle ID: ");
                v2.setId(sc.nextInt());
                sc.nextLine();

                System.out.print("Enter New Vehicle Name: ");
                v2.setVehicleName(sc.nextLine());

                System.out.print("Enter New Type: ");
                v2.setType(sc.nextLine());

                System.out.print("Enter New Rent Per Day: ");
                v2.setRentPerDay(sc.nextDouble());

                System.out.print("Enter New Quantity: ");
                v2.setQuantity(sc.nextInt());

                dao.updateVehicle(v2);
                break;

            case 3:
                System.out.print("Enter Vehicle ID to Delete: ");
                dao.deleteVehicle(sc.nextInt());
                break;

            case 4:
                System.out.print("Enter Vehicle ID to Search: ");
                Vehicle v = dao.searchVehicle(sc.nextInt());

                if (v != null) {
                    System.out.println("Vehicle ID : " + v.getId());
                    System.out.println("Vehicle Name : " + v.getVehicleName());
                    System.out.println("Type : " + v.getType());
                    System.out.println("Rent Per Day : " + v.getRentPerDay());
                    System.out.println("Quantity : " + v.getQuantity());
                } else {
                    System.out.println("Vehicle Not Found.");
                }
                break;

            case 5:
                List<Vehicle> list = dao.displayAllVehicles();

                for (Vehicle p : list) {
                    System.out.println("----------------------------");
                    System.out.println("Vehicle ID : " + p.getId());
                    System.out.println("Vehicle Name : " + p.getVehicleName());
                    System.out.println("Type : " + p.getType());
                    System.out.println("Rent Per Day : " + p.getRentPerDay());
                    System.out.println("Quantity : " + p.getQuantity());
                }

                if (list.isEmpty()) {
                    System.out.println("No Vehicles Found.");
                }

                break;

            case 6:
                System.out.println("Thank You!");
                break;

            default:
                System.out.println("Invalid Choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}
