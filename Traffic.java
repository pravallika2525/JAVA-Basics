package datatype;

import java.util.Scanner;

public class Traffic {
	public static void main(String[] args) {
		Scanner src =new Scanner(System.in);
		String trafficsignal = src.nextLine();
		System.out.println("Enter Traffic signal:");
		if(trafficsignal=="red") {
			System.out.println("PleaseStop");
			
		}
		else if(trafficsignal=="yellow") {
			System.out.println("Ready to go");
		}
		else if(trafficsignal=="green") {
			System.out.println("Please Go");
		}
		else {
			System.out.println("invalid");
			src.close();
		}
	}

}
