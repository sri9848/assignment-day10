package com.codegnan.assignmentday10;

import java.util.Scanner;

public class multiplicationtable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the which table you required :");
		int multi=sc.nextInt();
		for(int i=1;i<=10;i++) {
			System.out.println(multi +"X" +i +"="+i*multi);
		}
	}

}
