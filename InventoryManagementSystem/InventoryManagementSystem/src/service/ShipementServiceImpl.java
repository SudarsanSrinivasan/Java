package service;

import entity.Part;
import repository.InventoryDB;
import repository.ShipmentDB;
import utils.InputUtil;

public class ShipementServiceImpl implements ShipmentService {

	@Override
	public void ship() {

		System.out.println("Available parts: ");
		for (Part part : InventoryDB.getParts().values()) {
			System.out.println(part);
			System.out.println("=========================================================================");
		}
		int shipNo = InputUtil.getIntegerInput("How many products you want to ship?");
		String[] partNumbers = new String[shipNo];
		
		System.out.println("Which product you want to ship?");

		for (int i = 0; i < shipNo; i++) {
			partNumbers[i] = InputUtil.getStringInput("Enter part number:");
			if (InventoryDB.getParts().containsKey(partNumbers[i]))
				ShipmentDB.getShippedParts().add(InventoryDB.getParts().get(partNumbers[i]));

			InventoryDB.getParts().remove(partNumbers[i]);
			InventoryDB.getTagNumbers().remove(partNumbers[i]);
		}

		System.out.println("Shipped parts:");
		for (Part part : ShipmentDB.getShippedParts()) {
			System.out.println(part);
		}

	}

}
