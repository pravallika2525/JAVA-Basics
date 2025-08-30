package datatype;

import java.util.Scanner;

public class Dowhile {
public static void main(String[] args) {
	Scanner src=new Scanner(System.in);
	System.out.println("Enter your number:");
	int number=src.nextInt();
	int i=1;
	do {
		System.out.println("*");
		i++;
	}
	while(i<=number);
}
}
