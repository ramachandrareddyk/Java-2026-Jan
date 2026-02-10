package java_Sessions;

public class DataTypesConcept {
	
	
	
	public static void main(String[] args) {
		
		//Data types
		//1. Primitive data types: this all are reserved data types
			//Numeric type:
				//Integer Values:
					//Integer: byte, short, int, long
					//Floating Type: float, double
				//Character: char: A, 2, #
			//Boolean type: boolean(true/false)
		
		
		//2. Non Primitive data type: Create the object to use this data types
		//String, Array, ArrayList, HashMap
		
		
		//any word starts with lower case that is the key word
		System.out.println("----------------Byte Data Type-----------------");
		//1. byte
		//size: 1 byte= 8 bits
		//range: -128 to 127
		
		byte b = 10;
		//byte: Data type
		//b: variable name
		//= :is the assignment operater
		//10 is the value of b
		
		//byte b = 100; duplicate variable
		byte b1=100;
		
		byte b2= 127;
		
		b2=110;
		
		//byte b3=test;
		//byte b5=34.5;
		
		System.out.println(b);
		System.out.println(b1);
		System.out.println("b1");
		
		System.out.println("----------------Short Data Type-----------------");
		//2. short
		//Size: 2 bytes = 16 bits
		//range: -32768 to 32767 (-2^15 to 2^15-1)
		
		byte b4 = 2;
		short s2 = 2;
		
		short s=500;// 2 bytes
		short s1=1000;
		System.out.println(s);
		System.out.println(s1);
		s1=10000;
		System.out.println(s1);
		
		System.out.println("----------------int Data Type-----------------");
		
		//3. int 
		//Size: 4 bytes : 32 bits
		//range: -2147483648 to 2147483647 (-2^31 to 2^31-1)
		
		int i=100000;
		int i1=-100000;
		System.out.println(i);
		System.out.println(i1);
		
		int i2=2147483647;
		
		System.out.println("----------------Long Data Type-----------------");
		//4. Long
		//Size: 8 bytes : 64 bits
		//range: -2^63 to -2^63-1
		
		long l=10000000;
		System.out.println(l);
		long l1=12345678999L;
		
		//Mobile num, Account num, Aadhar num
		//in the String
		
		//Distence b/w sun and moon
		//Stars in unverse
		//
		
		System.out.println("----------------Float Data Type-----------------");
		//5. float:
		//range: after . it can take upto 6 or 7 decimal values
		//size: 4 bytes : 32 bits
		
		float x=23.4f;
		float x1=(float)55.9;
		
		System.out.println(x);
		System.out.println(x1);
		
		float x2=1234567899999.671234567888888f;
		
		System.out.println("----------------Double Data Type-----------------");
		
		//6. DOuble
		//Size: 8 bytes: 64 bits
		//range:  after . it can take upto 15 decimal values
		
		double d=100;//100.0
		System.out.println(d);
		double d1=123.89;
		System.out.println(d1);
		
		System.out.println("----------------Char Data Type-----------------");
		//7. char
		//Size: 2 bytes: 8 bits
		char ch='r';
		char ch1='3';
		char ch2='#';
		char ch3=' ';
		
		System.out.println(ch);
		System.out.println(ch3);
		
		char ch4=65;
		System.out.println(ch4);
		
		char ch5=101;
		System.out.println(ch5);
		
		System.out.println("----------------Char Data Type-----------------");
		//8. boolean
		
		boolean z= true;
		boolean z1= false;
		System.out.println(z);
		
	}

}
