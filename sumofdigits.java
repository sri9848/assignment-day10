package com.codegnan.assignmentday10;

import java.util.Scanner;

public class sumofdigits {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number ");
		int n=sc.nextInt();
		int total=0;
		int rem;
		while(n>0) {
			rem=n%10;
			total+=rem;
			n/=10;
		}
		System.out.println("The sum of total digit :"+total);
	}

}
