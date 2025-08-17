package repository;

import java.util.*;
import entity.Part;

public class InventoryDB {
	
	private static Map<String,Part> parts=new HashMap<>();
	private static Map<Part,List<Integer>> tagNumbers=new HashMap<>();

	public static Map<String, Part> getParts() {
		return parts;
	}

	public static void setParts(Map<String, Part> parts) {
		InventoryDB.parts = parts;
	}

	public static Map<Part, List<Integer>> getTagNumbers() {
		return tagNumbers;
	}

	public static void setTagNumbers(Map<Part, List<Integer>> tagNumbers) {
		InventoryDB.tagNumbers = tagNumbers;
	}

}
