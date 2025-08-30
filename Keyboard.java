package datatype;

import java.util.Scanner;


public class Keyboard {
public static void main(String[] args) {
	Scanner src = new Scanner(System.in);
	displaymenu();
	
	int keyword=src.nextInt();
	
switch(keyword) {
case 1:
	System.out.println("Janasena");
	break;
case 2:
	System.out.println("TDP");
	break;
case 3:
	System.out.println("ysrcp");
	break;
case 4:
	System.out.println("Bjp");
	break;
case 5:
	System.out.println("congress");
	break;
default:
	System.out.println("invalid option");
	break;

}
}

private static void displaymenu() {
	System.out.println("choose your vote:");
	System.out.println("________________");
	System.out.println("\t1.Janasena");
	System.out.println("\t2.TDP");
	System.out.println("\t3.ysrcp");
	System.out.println("\t4.Bjp");
	System.out.println("\t5.congress");
	System.out.println("________________");
	
}
}
