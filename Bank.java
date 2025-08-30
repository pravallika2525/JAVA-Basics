package datatype;

import java.util.Scanner;

public class Bank {
public static void main(String[] args) {
	Scanner src = new Scanner(System.in);
	int withdrawamount=src.nextInt();
	System.out.println("enter withdrawamount");
	int balance =src.nextInt();
	System.out.println("enter balance:");
	if(balance > withdrawamount) {
		if(withdrawamount>=200) {
			System.out.println("You can draw amount");
		}
		else {
			System.out.println("unable to draw");
		}
	}
		else {
			System.out.println("Your balance is less");
			src.close();
		
	}
	
}
}
