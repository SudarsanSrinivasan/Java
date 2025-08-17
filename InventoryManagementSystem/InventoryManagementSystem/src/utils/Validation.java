package utils;


import repository.Credentials;

public class Validation {
	
	public static boolean validate(String username, String password) {
		
		if(username.equals(Credentials.getUsername()) && password.equals(Credentials.getPassword())) return true;
		else return false;
	}

	public static boolean validate(String partNumber) {
	
		if(partNumber.length() == 9 && partNumber.substring(4).contains(".")) return true;
		else return false; 
	}
}
