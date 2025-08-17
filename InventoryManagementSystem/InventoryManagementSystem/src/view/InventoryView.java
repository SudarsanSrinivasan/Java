package view;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import exceptions.PartMismatchException;
import repository.Credentials;
import service.InnventoryServiceImpl;
import service.ShipementServiceImpl;
import utils.InputUtil;
import utils.Validation;

public class InventoryView {
	
	private InnventoryServiceImpl inventoryService=new InnventoryServiceImpl();
	private ShipementServiceImpl shipmentService = new ShipementServiceImpl();

	public void inventory() throws IOException,PartMismatchException {

		try {
			Properties property = new Properties();
			property.load(new FileInputStream("config.properties"));
			Credentials.setUsername(property.getProperty("username"));
			Credentials.setPassword(property.getProperty("password"));
		} catch (IOException e) {
			System.err.println("File Not Found !");
		}
		
		System.out.println("==============");
		System.out.println("  Login page  ");
		System.out.println("==============");

		int attempts = 0,pick = 0;
		
			while (attempts != 3) {
				String username = InputUtil.getStringInput("Enter username");
				String password = InputUtil.getStringInput("Enter password");
				
				if (Validation.validate(username, password)) {
					
					System.out.println("Login successful");
					do {
						pick=InputUtil.getIntegerInput("1. ADD NEW PART\n2. REMOVE PART\n3. VIEW ALL PARTS\n4. UPDATE PART QUANTITY\n5. SHIPMENT\n6. LOGOUT");
						
						if( pick == 1 ) inventoryService.addPart();
						if( pick == 2 ) inventoryService.removePart();
						if( pick == 3 ) inventoryService.viewAllParts();
						if( pick == 4 ) inventoryService.updateQuantity();
						if( pick == 5 ) shipmentService.ship();
						
					}while(pick != 6);
				} else {
					System.out.println("Login failed");
					attempts++;
				}
			}
		
	}

}
