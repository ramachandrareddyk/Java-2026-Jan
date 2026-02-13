package java_Sessions;

public class LoopsConcept {

	public static void main(String[] args) {
		//1 to 10
//		System.out.println("1");
//		System.out.println("2");
//		System.out.println("3");
//		System.out.println("10");
		
		//1. While loop
		//2. for loop
		//3. do while loop
		
		//1. while loop
		
		System.out.println("===============while loop==============");
		
		int i=0;
		while(i<=10) {//1<10, 2<10,3<10...9<10 
			System.out.println(i);//1 2 3 456789 10
			//i++;//10
			//++i;
			i=i+1;
			//if we run without incremental statement loop will run infinite times
		}
		
		int k=0;
		while(k<50) {
			System.out.println("Hello Java");
			k++;
		}
		
		//1 to 50
		
		int p=1;
		while(p<=50) {//1<50,2<50,3<50 4<50, 5<50
			System.out.println(p);//1 2 3 4 5
			//p++;//5 will not print
			if(p==5) {
				System.out.println("Selenium Testing");
				break;//it will break the loop not  if condition
			}
			p++;//2 3 4 5
		}
		
		int x=10;
		while(x>=1) {
			System.out.println(x);
			x--;
		}
		
		System.out.println("===============for loop==============");
		//1 to 10 using for loop
		//int d=1;
		for(int d=1;d<=10;d++) {
			System.out.println(d);//1
			//d++;
		}
		
//		for(int y=0;;y++) {// by default it will take as true. loop will run infinite times
//			System.out.println(y);
//		}//we can give true directly but not false
		
		for(short s=1; s<=100;s++) {
			System.out.println(s);
			if(s%2==0){			
				System.out.println("Hello "+s);
				break;
			}
		}
		System.out.println("-----------");
		
		for(int z=-1;z>=-10;z--) {
			System.out.println(z);
		}
		
		for(char ch='a';ch<='z';ch++) {
			System.out.println(ch);
		}
		
		for(int x1='c';x1<='z';x1++) {
			System.out.println(x1);
		}
		
		for(double d=2.0;d<=10;d++) {
			System.out.println(d);//
		}
		
		//0,10,20,30...100
		for(int g=0;g<=100;g=g+10) {
			System.out.println(g);
		}
		
//		for(;;) {
//			System.out.println("Welcome to hotel Taj");
//		}
		
		System.out.println("===============do while loop==============");
		
		int v=10;
		do {
			System.out.println(v);
			v--;
		}while(v>=1);
		
		//dif b/w while loop and for loop
		
		//while loop
		//1. when number of iterations are not fixed we can use while loop
		//2. calender handling
		//3. infinite scrolling facebook, linkdin, intagram, x, Swiggy
		//4. while loading page
		//5. handling web table
		
		
		
		
		//for loop
		//1. when number of iterations are fixed we can use for loop
		//2. Array, Array list
		//3. footer links
		//4 dropdowns
		//5 Movie tikets
		

	}

}
