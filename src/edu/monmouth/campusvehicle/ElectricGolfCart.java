package edu.monmouth.campusvehicle;

public class ElectricGolfCart extends CampusVehicle {
	
	// Instance variables
	private int batteryLevel;
	
	// Constructor 
	public ElectricGolfCart(int batteryLevel, String id, 
			String location, boolean available, Color color) throws CampusVehicleException {
		super(id, location, available, color);
		setBatteryLevel(batteryLevel);
	}
	
	// Accessor for the BatteryLevel
	public int getBatteryLevel() {
		return batteryLevel;
	}
	
	// Mutator 
	public void setBatteryLevel(int batteryLevel) throws CampusVehicleException {
		if ( batteryLevel < 0 || batteryLevel > 100) {
			this.batteryLevel = CampusVehicleConstants.DEFAULT_BATTERY_LEVEL;
			throw new CampusVehicleException("Invalid battery level! (Must be between 0-100)");
		}
		else {
			this.batteryLevel = batteryLevel;
		}
	}
	
	// toString method that Overrides the CampusVehicles toString() method
	@Override
	public String toString() {
		return super.toString() + "\nBattery Level: " + batteryLevel;
	}
	
	// checkOut method that Overrides the CampusVehicles checkOut() method
	@Override
	public void checkOut() throws CampusVehicleException {
		if ((isAvailable() == true) && (batteryLevel > 20)) {
			setAvailable(false);
		}
		else {
			throw new CampusVehicleException("Vehicle cannot be checked out! (Insufficient battery or not available)");
		}
	}

}
