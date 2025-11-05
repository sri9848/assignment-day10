package com.codegnan.assignmentday10;

import java.util.Scanner;

public class Armstrong {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number ");
		int n=sc.nextInt();
		int sum=0;
		int temp=n;
		while(n>0) {
			
			int rem=n%10;
			
			sum=sum+(rem*rem*rem);
			n/=10;
			
		}
		if( temp == sum) {
			System.out.println("YES");
		}
		else {
			System.out.println("NO");
		}
		
	}

}
