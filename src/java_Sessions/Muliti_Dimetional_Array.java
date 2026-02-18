package java_Sessions;

import java.util.Arrays;

public class Muliti_Dimetional_Array {

	public static void main(String[] args) {
		
		//1 2 3 4 5 
		
		//00
		//01
		//02
		//10
		//11
		//12
		
		int []i= new int[10];
		
		int arr[][]= new int[2][3];
		//2 columns
		//3 rows
		//size of array=2x3=6
		
		System.out.println(arr.length);//
		
		arr[0][0]=3;
		arr[0][1]=6;
		arr[0][2]=9;
		arr[1][0]=2;
		arr[1][1]=4;
		arr[1][2]=6;
		
		System.out.println(arr[1][1]);//4
		
		for(int j=0;j<2;j++) {//outer loop
			for(int k=0;k<3;k++) {//inner loop
				System.out.println(arr[j][k]);
			}
		}
		
		int arr1[][]= {{1,2},{3,4},{5,6}};
		
		int x[][][]=new int [5][5][5];//5x5x5=125
		System.out.println(x.length);//5
		
		int [][]marks= {{85, 90, 88},{76,75,79},{56,78,64}};
		
		System.out.println(Arrays.toString(marks[0]));
		System.out.println(Arrays.toString(marks[1]));
		System.out.println(Arrays.toString(marks[2]));
		
		

	}

}
