package edu.monmouth.campusvehicle;

public class CampusVehicle {

	// class attributes
	private String id;
	private String location;
	private boolean available;
	private Color color;

	// Default constructor setting the attributes to default values
	public CampusVehicle() throws CampusVehicleException {
		 this(CampusVehicleConstants.DEFAULT_ID,CampusVehicleConstants.DEFAULT_LOCATION,
			  CampusVehicleConstants.DEFAULT_AVAILABLE,
			  CampusVehicleConstants.DEFAULT_COLOR);
	}

	// constructor setting attributes to parameter value, apart from color which is
	// set to default
	public CampusVehicle(String id, String location, boolean available) throws CampusVehicleException {
		this(id, location, available, CampusVehicleConstants.DEFAULT_COLOR);
	}

	// Using delegation by calling the three parameter constructor and then setting
	// the color
	public CampusVehicle(String id, String location, boolean available, Color color) throws CampusVehicleException {
		setId(id);
		setLocation(location);
		setAvailable(available);
		setColor(color);
	}

	// accessor for the id attribute
	public String getId() {
		return id;
	}

	// Updated setId method based on what is said in point 2
	public void setId(String id) throws CampusVehicleException{
		if ((id != null) && (id.equals("") == false) && (id.length() >= CampusVehicleConstants.LOWER_ID_LIMIT)
				&& (id.length() <= CampusVehicleConstants.UPPER_ID_LIMIT)
				&& (id.substring(0, 2).equalsIgnoreCase("mu"))) {
			this.id = id.toLowerCase();
		} else {
			this.id = "UNKNOWN"; // Point number 3
			throw new CampusVehicleException("Invalid ID!");
		}
	}

	// accessor for the location
	public String getLocation() {
		return location;
	}

	// Refactoring the setLocation method by comparing location an array of
	// locations
	public void setLocation(String location) throws CampusVehicleException{
		boolean validLocation = false;
		for (String value : CampusVehicleConstants.LOCATIONS) {
			if ((location.toLowerCase()).equals(value)) {
				validLocation = true;
				break;
			}
		}

		if ((location != null) && (location.equals("") == false) && (validLocation == true)) {
			this.location = location.toLowerCase();
		} else {
			this.location = "UNKNOWN"; // point 5
			throw new CampusVehicleException("Invalid location!");
		}

	}

	
	public boolean isAvailable() {
		return available;
	}

	public void setAvailable(boolean available) {
		this.available = available;
	}

	// Updated method based on point 6
	public void checkOut() throws CampusVehicleException {
		if (this.available == true) {
			available = false;
		}
		else {
			throw new CampusVehicleException("Vehicle cannot be checked out! (Vehicle is not available)");
		}

	}

	public void returnVehicle() {
		available = true;
	}

	// The mutator method for the color variable
	public void setColor(Color color) {
		this.color = color;
	}

	// The accessor method for the color variable
	public Color getColor() {
		return color;
	}
	
	// CampusVehicle's toString method which overrides the object class's toString method
	@Override
	public String toString() {
		return "Id: " + id + "\nLocation; " + location + "\nAvailable: " + available + "\nColor: " + color;
	}

}
