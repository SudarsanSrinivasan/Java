package repository;

import java.util.ArrayList;
import java.util.List;

import entity.Part;

public class ShipmentDB {
	
	private static List<Part> shippedParts=new ArrayList<>();

	public static List<Part> getShippedParts() {
		return shippedParts;
	}

}
