package exceptions;

public class PartMismatchException  extends Exception{
	
	String message;
	
	public PartMismatchException(String message) {
		super(message);
		this.message=message;
	}

}
