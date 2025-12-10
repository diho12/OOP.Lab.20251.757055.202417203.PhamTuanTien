package hust.soict.dsai.lab01;

import java.util.Scanner;

public class SolveEquation {
	
	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("Choose:\n1.First-degree equation.\n2.System of first-degree equation.\n"
			+ "3.Second-degree equation.\npress any key to exit...");
	String option= sc.nextLine();
	
	switch(option) {
	case "1":
		System.out.println("Solve ax+b=0");
		System.out.println("Enter a,b:");
		int a= sc.nextInt();
		int b= sc.nextInt();
		if(a==0) {System.out.println("Infinite solutions"); break;}
		System.out.println("x = "+(-b/(double)a)); break;
		
	case "2":
		System.out.println("Solve a11*x1 + a12*x2= b1, a21*x1 + a22*x2= b2.");
		System.out.println("Enter a11,a12,b1,a21,a22,b2:");
		int a11= sc.nextInt();
		int a12= sc.nextInt();
		int b1= sc.nextInt();
		int a21= sc.nextInt();
		int a22= sc.nextInt();
		int b2= sc.nextInt();
		
		double x=a11/(double)a21;
		double y=a12/(double)a22;
		double z=b1/(double)b2;
		if(x==y && x==z) { System.out.println("Infinite solutions"); break;}
		if(x==y && x!=z) { System.out.println("No solution"); break;}
		int D=a11*a22-a12*a21;
		int D1=b1*a22-b2*a12;
		int D2=a11*b2-a21*b1;
		System.out.println("x1 = " +D1/(double)D +", x2 = " +D2/(double)D); break;
		
	case "3":	
		System.out.println("Solve ax^2 + bx + c = 0");
		System.out.println("Enter a,b,c:");
		double p= sc.nextInt();
		double q= sc.nextInt();
		double m= sc.nextInt();
		double n=q*q- 4*m*p;
		
		if (n==0) {System.out.println("x = " + (-q / (2.0 * p))); break;}
		if (n<0) {System.out.println("No solution"); break;}
		double x1= ( -q + Math.sqrt(n) )/2, x2= ( -q - Math.sqrt(n) )/2;
		System.out.println("x1= " +x1 +", x2= " +x2 +"."); break;
		
		
	default : break;
	}
	
	System.exit(0);
}
}
