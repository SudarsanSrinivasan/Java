package service;

import exceptions.PartMismatchException;

public interface InventoryService {
	
	public void addPart() throws PartMismatchException;
	public void removePart() throws PartMismatchException ;
	public void viewAllParts();
	public void updateQuantity() throws PartMismatchException;
}
