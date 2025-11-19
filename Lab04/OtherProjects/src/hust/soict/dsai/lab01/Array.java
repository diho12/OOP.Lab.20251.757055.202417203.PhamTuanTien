package hust.soict.dsai.lab01;

import java.util.Vector;
import java.util.Collections;
import java.util.Scanner;

public class Array {
	public static void main(String[] args) {
		Vector<Integer> ar = new Vector<>();
		Scanner sc = new Scanner(System.in);
		int sum=0;	
		System.out.println("Enter the length of array:");
		int n=sc.nextInt();
		System.out.println("Enter array:");
		for(int i=0 ; i<n ; i++) {
			int num = sc.nextInt();
			ar.add(num);
			sum+=num;
		}
		//Sort
		Collections.sort(ar);
		System.out.println("The sorted array:" +ar);
		System.out.println("Sum of the array elements is " +sum +", the average is " + sum/(double)n  +".");
		System.exit(0);
	}
}
