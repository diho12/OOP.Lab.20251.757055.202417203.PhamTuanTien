package hust.soict.dsai.lab01;

import java.util.Scanner;

public class PrintTriangle {
	public static void main(String[] agrs) {
		Scanner sc= new Scanner(System.in);
		int n=0;
		System.out.println("Enter height n:");
		n=sc.nextInt();
		int height=0;
		for(int j=n;j>=1;j--) {
			
		//print space 
		for(int i=j;i>=0;i--) {
			System.out.print(" ");
		}
		
		height++;
		//print * for triangle
		for(int i=0;i<n+height-j;i++) {
			System.out.print("*");
		}
		
		System.out.println();
		}
		
		System.exit(0);
	}
}
