package entity;

public class Part {

	private String partName;
	private String partNumber;
	private int quantity;
	private String desc;
	
	public Part(String partName, String partNumber, int quantity, String desc) {
		super();
		this.partName = partName;
		this.partNumber = partNumber;
		this.quantity = quantity;
		this.desc=desc;
	}

	public String getDesc() {
		return desc;
	}

	public void setDesc(String desc) {
		this.desc = desc;
	}

	public String getPartName() {
		return partName;
	}

	public void setPartName(String partName) {
		this.partName = partName;
	}

	public String getPartNumber() {
		return partNumber;
	}

	public void setPartNumber(String partNumber) {
		this.partNumber = partNumber;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	
	@Override
	public String toString() {
		return "Part name: "+getPartName()+" Part number: "+getPartNumber()+" Part Quantity: "+getQuantity()+"\nDescription: "+getDesc();
	}
}
