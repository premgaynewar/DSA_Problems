package array;

import java.util.Scanner;

public class Array1d {
	int num = 0;
	int[] arr = new int[3];

	public Array1d(int num) {
		this.num = num;
		
	}

	Scanner sc = new Scanner(System.in);

	public void accept() {
		System.out.println("Enter number of students : ");
		num= sc.nextInt();
		int j = 1;
		
		while(j<=num)
		{
			int avg=0;
			System.out.println("Enter marks of " + j + "student");
			for (int i = 0; i < arr.length; i++) {
				arr[i]=sc.nextInt();
				avg=avg+arr[i];
			}
			j++;
			System.out.println("Sum :"+avg);
			System.out.println("average :"+avg/3);
			
			
		}
	}

	
	
	
	
	

}