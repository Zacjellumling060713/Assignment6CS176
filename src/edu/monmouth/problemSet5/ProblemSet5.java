package edu.monmouth.problemSet5;

import edu.monmouth.campusvehicle.*;
import java.time.LocalDate;

public class ProblemSet5 {

	public static void main(String[] args) {
		// declare an array of references to CampusVehicles
		CampusVehicle[] vehicleArray;

		// allocate memory to store 6 references to CampusVehicles
		vehicleArray = new CampusVehicle[6];

		// verify the Color values used here match yours
		ElectricGolfCart golfCart1 = new ElectricGolfCart(90, "muGolf Cart 1", "University Bluffs", true, Color.BLACK);

		ElectricGolfCart golfCart2 = new ElectricGolfCart(80, "muGolf Cart 2", "Library", true, Color.GREEN);

		ElectricGolfCart golfCart3 = new ElectricGolfCart(15, "muGolf Cart 3", "Library", true, Color.GREEN);

		MaintenanceTruck maintenanceTruck1 = new MaintenanceTruck(LocalDate.now(), "muTruck 1", "Laurel Hall", true,
				Color.WHITE);

		MaintenanceTruck maintenanceTruck2 = new MaintenanceTruck(LocalDate.of(2026, 9, 1), "muTruck 2", "Laurel Hall",
				true, Color.WHITE);

		MaintenanceTruck maintenanceTruck3 = new MaintenanceTruck(LocalDate.of(2026, 11, 9), "muTruck 3", "Laurel Hall",
				true, Color.WHITE);

		// populate the array with the above CampusVehicles
		vehicleArray[0] = golfCart1;
		vehicleArray[1] = golfCart2;
		vehicleArray[2] = golfCart3;
		vehicleArray[3] = maintenanceTruck1;
		vehicleArray[4] = maintenanceTruck2;
		vehicleArray[5] = maintenanceTruck3;

		// use a looping construct to print each CampusVehicle in the array
		System.out.println("Vehicles in vehicleArray:\n");
		for (CampusVehicle vehicle : vehicleArray) {
			System.out.println(vehicle);
			System.out.println();
		}

		// invoke each CampusVehicle's checkOut()
		for (CampusVehicle vehicle : vehicleArray) {
			vehicle.checkOut();
		}

		// after checking out determine if each CampusVehicle is available
		System.out.println("Checking if vehicles are available:\n");
		for (CampusVehicle vehicle : vehicleArray) {
			System.out.println("Id: " + vehicle.getId());
			System.out.println("Available: " + vehicle.isAvailable());
			System.out.println();
		}
		// if still available:
		// determine type of CampusVehicle
		// for MaintenanceTruck setLastCheckUp to today
		// for ElectricGolfCart setBatteryLevel to 90

		for (CampusVehicle vehicle : vehicleArray) {
			if (vehicle.isAvailable() == true) {
				if (vehicle instanceof MaintenanceTruck) {
					((MaintenanceTruck) vehicle).setLastCheckUp(LocalDate.now());
				} else {
					((ElectricGolfCart) vehicle).setBatteryLevel(90);
				}
			}
		}

		// checkOut() again
		for (CampusVehicle vehicle : vehicleArray) {
			vehicle.checkOut();
		}

		// determine if CampusVehicle is available
		System.out.println("Checking if vehicles are available after fix:\n");
		for (CampusVehicle vehicle : vehicleArray) {
			System.out.println("Id: " + vehicle.getId());
			System.out.println("Available: " + vehicle.isAvailable());
			System.out.println();
		}

	}

}
