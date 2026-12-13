package edu.monmouth.campusvehicle;

import java.time.LocalDate;

public class CampusVehicleConstants {
	// public static final constants

	public static final String DEFAULT_ID = "UNKNOWN";
	public static final String DEFAULT_LOCATION = "UNKNOWN";
	public static final Color DEFAULT_COLOR = Color.UNKNOWN;
	public static final boolean DEFAULT_AVAILABLE = true;
	public static final int UPPER_ID_LIMIT = 18;
	public static final int LOWER_ID_LIMIT = 6;
	public static final String LOCATIONS[] = { "library", "university bluffs", "parking lot", "spruce hall",
	"laurel hall" };
	public static final int ARRAY_SIZE = 10;
	public static final int BLUFF_ARRAY_SIZE = 2;
	public static final int INIT_ARRAY_SIZE = 5;
	public static final int CHECK_UP_DAYS = 10;
	public static final int DEFAULT_BATTERY_LEVEL = 0;
	public static final LocalDate DEFAULT_TIME = LocalDate.now();

	// private non-instantiable default constructor
	private CampusVehicleConstants() {
	}

}
