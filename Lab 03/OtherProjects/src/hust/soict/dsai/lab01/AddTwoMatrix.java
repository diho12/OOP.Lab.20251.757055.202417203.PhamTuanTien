package hust.soict.dsai.lab01;

import java.util.Scanner;

public class AddTwoMatrix {
	public static void main(String[] args) {
		
	Scanner sc= new Scanner(System.in);
	System.out.println("Enter size of maxtrix ");
	int n= sc.nextInt(), m= sc.nextInt();
	int a[][]= new int[n][m];
	int b[][]= new int[n][m];
	int c[][]= new int[n][m];
	System.out.println("Enter matrix a :");
	for(int i=0 ; i<n ;i++) {
		for(int j=0; j<m ;j++) {
			a[i][j] = sc.nextInt();
			c[i][j] += a[i][j];
		}
	}
	System.out.println("Enter matrix b :");
	for(int i=0 ; i<n ;i++) {
		for(int j=0; j<m ;j++) {
			b[i][j] = sc.nextInt();
			c[i][j] += b[i][j];
		}
	}
	System.out.println("The sum matrix :");
	for(int i=0 ; i<n ;i++) {
		if(i!=0)System.out.println();
		for(int j=0; j<m ;j++) {
			System.out.print(c[i][j] +" ");
		}
	}
}
}
