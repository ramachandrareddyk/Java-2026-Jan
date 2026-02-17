package java_Sessions;

import java.util.Arrays;

public class ArraysConcept {

	public static void main(String[] args) {
	
		int x=10;
		x=20;
		x=30;
		
		String s="Hello";
		s="Selenium";
		
		//Array:
		//Similar type of data
		
		
		//1. Static Array
		//2. Dynamic Array
		
		//limitations of static array
		//Size is fixed(static array): to over come this limitation we have to use ArrayList(Dynamic)
		//can store only similar type of data: Object array--Still it is static
		
		int []i = new int[6];
		//int- Data type
		//i- ref
		//[]-array
		//= assignment operater
		//new -keyword to create object
		
		//store the values in index basis
		//0,1,2,3,4,5
		
		System.out.println(i[0]);//0
		System.out.println(i[3]);//0
		
		i[0]=25;
		i[1]=35;
		i[2]=45;
		i[3]=55;
		
		int len = i.length;
		System.out.println(len);//6
		
		System.out.println(i[0]);//25
		System.out.println(i[3]);//55
		System.out.println(i[5]);//0
		
		System.out.println("Lowest index "+0);
		System.out.println("Highest index ="+(len-1));//6-1=5
		
		//System.out.println(i[6]);//ArrayIndexOutOfBoundsException
		
		//System.out.println(i[-1]);//ArrayIndexOutOfBoundsException
		
		System.out.println(Arrays.toString(i));
		
		System.out.println("------");
		for(int k=0;k<i.length;k++) {//0<6, 1<6,...5<6, 6<=6
			System.out.println(i[k]);//i[0],i[1]..i[5],i[6]
			
			
		}
		
		int a[] = new int[10];
		//LW-0
		//H I-9
		a[0]=100;
		a[1]='a';
		a[2]='b';
		a[3]=345;
		
		//System.out.println(a[10]);//ArrayIndexOutOfBoundsException
		System.out.println((char)a[1]);//1
		System.out.println(a[1]);//97 ascci value
		
		
		System.out.println(a.length);//10
		
		
		//Array literals
		int num[]= {10,20,30,40,50,60};
		System.out.println(num.length);//6
		System.out.println("Low Index "+0);
		System.out.println("High Index="+(num.length-1));
		
		System.out.println(num[1]);//20
		System.out.println(num[5]);//60
		
		int length=num.length;
		
		for(int j=0;j<length;j++) {
			System.out.println(num[j]);
		}
		
		String str[]=new String[5];
		System.out.println(str[0]);//null
		
		str[0]="Chrome";
		str[1]="safari";
		str[2]="firefox";
		str[1]="edge";
		
		for(int j=0;j<str.length;j++) {
			System.out.println(str[j]);
		}
		
		char ch[]= new char[5];
		ch[0]='a';
		ch[2]=98;
		
		System.out.println(ch[2]);//b
		
		for(int j=0;j<ch.length;j++) {
			System.out.println(ch[j]);
		}
		
		double d[]=new double[10];
		d[0]=89.9;
		d[1]=456.98;
		d[3]=67;
		
		System.out.println(d[3]);//67.0
		System.out.println(d[4]);//0.0
		
		System.out.println(Arrays.toString(d));
		
		//employee data
		//name-String
		//id- int
		//slar-double
		//isper-bool
		//gender-char
		
		Object emp[]= new Object[5];
		emp[0]="Manoj";
		emp[1]=1145;
		emp[2]=456789.90;
		emp[3]=true;
		emp[4]='M';
		
		for(int j=0;j<emp.length;j++) {
			System.out.println(emp[j]);
		}
		
		

	}

}
