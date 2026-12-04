package ultraBasic;

import java.util.Scanner;

public class EvenOdd {
	public static void main(String[] args) {
		//test comment
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number ");
		int a = sc.nextInt();
		if (a % 2 == 0) {
			System.out.println("Number " + a + " is a Even Number");
		} else
			System.out.println("Number " + a + " is a Odd Number");
	}
}
