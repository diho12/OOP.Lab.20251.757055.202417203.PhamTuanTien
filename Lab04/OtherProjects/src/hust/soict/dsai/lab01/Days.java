package hust.soict.dsai.lab01;

import java.util.Scanner;

public class Days {
	public static void main(String[] agrs) {
	int year;
	String month;
	Scanner sc= new Scanner(System.in);
	Months current= new Months(-1,"");
	
	do {
		System.out.println("Enter year:");
		year=sc.nextInt();sc.nextLine();
		System.out.println("Enter month:");
		month=sc.nextLine();
		
		current.month=month;
		current.year=year;
		if(current.getMonth(month) ==-1 || year <=0) { System.out.println("Please enter again!"); continue;}
		break;
	}while(true);
	
	System.out.println(current.month +"/" +current.year +" has " +current.getDays() +" days.");
	System.exit(0);
	}
}
