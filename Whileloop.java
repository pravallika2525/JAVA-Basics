package datatype;

import java.util.Scanner;

public class Whileloop {
public static void main(String[] args) {
	Scanner src=new Scanner(System.in);
	System.out.println("Enter your number:");
	int number=src.nextInt();
	int i=1;
	while(i<=number) {
		System.out.print("*");
		i++;
	}
}
}
