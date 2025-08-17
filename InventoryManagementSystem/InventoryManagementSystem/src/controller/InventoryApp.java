package controller;

import java.io.IOException;

import exceptions.PartMismatchException;
import view.InventoryView;

public class InventoryApp {
	
	public static void main(String[] mohan)throws IOException, PartMismatchException {
		
		try {
			new InventoryView().inventory();
		}catch(IOException e) {
			System.out.println("ERROR: "+e.getMessage());
		}catch(PartMismatchException e) {
			System.out.println(e.getMessage());
		}
		
	}

}
