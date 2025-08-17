package service;

import java.util.ArrayList;
import entity.Part;
import exceptions.PartMismatchException;
import repository.InventoryDB;
import utils.InputUtil;
import utils.Validation;

public class InnventoryServiceImpl implements InventoryService {

	@Override
	public void addPart() throws PartMismatchException {

		String partName = InputUtil.getStringInput("Enter Part Name:") + " " + InputUtil.getStringInput("");
		String partNumber = InputUtil.getStringInput("Enter Part Number:");
		if (!Validation.validate(partNumber)) {
			throw new PartMismatchException("Invalid part number");
		}
		int quantity = InputUtil.getIntegerInput("Enter " + partName + "'s quantity:");
		String desc = InputUtil.getStringInput("Give Description in three words:") + " " + InputUtil.getStringInput("")
				+ " " + InputUtil.getStringInput("");

		InventoryDB.getParts().put(partNumber, new Part(partName, partNumber, quantity, desc));

		for (int i = 1, j = 11; i <= quantity; i++, j += 2) {
			InventoryDB.getTagNumbers().computeIfAbsent(InventoryDB.getParts().get(partNumber), k -> new ArrayList<>())
					.add(j);
		}
	}

	@Override
	public void removePart() throws PartMismatchException {

		String removePartNumber = "";
		System.out.println("Available parts:");
		for (Part part : InventoryDB.getParts().values()) {
			System.out.println(part);
			System.out.println("=========================================================================");
		}
		removePartNumber = InputUtil.getStringInput("Which Part number you want to remove?");
		if (Validation.validate(removePartNumber)) {
			if (InventoryDB.getParts().containsKey(removePartNumber)) {
				InventoryDB.getParts().remove(removePartNumber);
				InventoryDB.getTagNumbers().remove(removePartNumber);
			} else {
				System.out.println("No such part exist!");
			}
		}
		else
		{
			throw new PartMismatchException("Part number mismatch");
		}
	}

	@Override
	public void viewAllParts() {

		for (Part part : InventoryDB.getParts().values()) {
			System.out.println(part);
			System.out.print("Tag numbers for each product: ");
			for (Integer tagNo : InventoryDB.getTagNumbers().get(part)) {
				System.out.print(" | " + tagNo + " | ");
			}
		}
	}

	@Override
	public void updateQuantity() throws PartMismatchException {

		String updatePart = "";
		System.out.println("Available parts: ");
		for (Part part : InventoryDB.getParts().values()) {
			System.out.println(part);
			System.out.println("=========================================================================");
		}
		updatePart = InputUtil.getStringInput("Which part's quantity need to be updated?");
		if (!Validation.validate(updatePart)) {
			throw new PartMismatchException("Invalid part number");
		}
		int oldQuantity = InventoryDB.getParts().get(updatePart).getQuantity();
		int newQuantity = InputUtil.getIntegerInput("Enter new Quantity:");
		if (InventoryDB.getParts().containsKey(updatePart)) {
			InventoryDB.getParts().get(updatePart).setQuantity(newQuantity);
		} else {
			System.out.println("No such part exist");
		}
		if (newQuantity > oldQuantity) {

			int update = newQuantity - oldQuantity;
			int size = InventoryDB.getTagNumbers().get(InventoryDB.getParts().get(updatePart)).size();
			int start = InventoryDB.getTagNumbers().get(InventoryDB.getParts().get(updatePart)).get(size - 1);
			System.out.println(start);
			for (int i = start + 2; i < update; i++) {
				InventoryDB.getTagNumbers().get(InventoryDB.getParts().get(updatePart)).add(i);
			}
		}

		if (newQuantity < oldQuantity) {

			int update = oldQuantity - newQuantity;

			for (int i = 0; i < update; i++) {
				InventoryDB.getTagNumbers().get(InventoryDB.getParts().get(updatePart)).remove(i);
			}
		}

	}

}
