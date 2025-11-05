package com.codegnan.assignmentday10;

import java.util.Scanner;

public class CountDigitinNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number :");
		int n=sc.nextInt();
		int count=0;
		while(n>0) {
			int rem=n%10;
			count++;
			n/=10;
		}
		System.out.println("The count of all number is : "+count);
	}

}
