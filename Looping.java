package datatype;

import java.util.Scanner;

public class Looping {
public static void main(String[] args) {
	Scanner src=new Scanner(System.in);
	System.out.println("no.of times to be print");
	int number=src.nextInt();
	for(int i=0;i<number;i++) {
		System.out.print("*");
	}
}
}
