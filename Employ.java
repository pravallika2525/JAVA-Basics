package datatype;

import java.util.Scanner;

public class Employ {
public static void main(String[] args) {
	Scanner src = new Scanner(System.in);
	int salary =src.nextInt();
	System.out.println("enter salary");
	if(salary > 50000)
	{
		System.out.println("The Employ will work");
	}
	
	else {
   System.out.println("The employe leave the job");
   src.close();
   
	}  
}
}
