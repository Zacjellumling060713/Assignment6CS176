package edu.monmouth.campusvehicle;

import java.time.LocalDate;

public class MaintenanceTruck extends CampusVehicle {
	// Instance variables
	private LocalDate lastCheckUp;
	
	// Constructor
	public MaintenanceTruck(LocalDate lastCheckUp, String id, String location,
			boolean available, Color color) throws CampusVehicleException {
		super(id, location, available, color);
		setLastCheckUp(lastCheckUp);
	}
	
	// Accessor for the lastCheckUp variable
	public LocalDate getLastCheckUp() {
		return lastCheckUp;
	}
	
	// Mutator for the lastCheckUp variable
	public void setLastCheckUp(LocalDate lastCheckUp) throws CampusVehicleException {
		if (lastCheckUp == null || lastCheckUp.isAfter(LocalDate.now())) {
			this.lastCheckUp = CampusVehicleConstants.DEFAULT_TIME;
			throw new CampusVehicleException("Invalid date! (Cannot be null or in the future)");
		}
		else {
			this.lastCheckUp = lastCheckUp;
		}
	}
	
	// toString method that Overrides the CampusVehicles toString() method
	@Override
	public String toString() {
		return super.toString() + "\nLast check up: " + lastCheckUp; 
	}
	
	// checkOut method that Overrides the CampusVehicles checkOut() method
	@Override
	public void checkOut() throws CampusVehicleException {
		if ((isAvailable() == true) && (lastCheckUp.isAfter(LocalDate.now().minusDays(CampusVehicleConstants.CHECK_UP_DAYS)))) {
			setAvailable(false);
		}
		else {
			throw new CampusVehicleException("Vehicle cannot be checked out! (Checkup has not been done in the last 10 days or not available)");
		}
	}

}
