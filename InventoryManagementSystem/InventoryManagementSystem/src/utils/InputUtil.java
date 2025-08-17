package utils;

import java.util.Scanner;

public class InputUtil {
	
	private static Scanner s=new Scanner(System.in);
	
	public static String getStringInput(String prompt) {
		System.out.println(prompt);
		return s.next();
	}

	public static int getIntegerInput(String prompt) {
		System.out.println(prompt);
		return s.nextInt();
	}
}
