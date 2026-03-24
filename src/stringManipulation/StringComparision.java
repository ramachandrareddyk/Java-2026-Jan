package stringManipulation;

public class StringComparision {
	
	
	public static void main(String[] args) {
		
		String s1="Sachin";
		String s2="Sachin";
		String s3=new String("Sachin");
		String s4="Surya";
		
		System.out.println(s1.equals(s2));//true
		System.out.println(s1.equals(s3));//true
		System.out.println(s1.equals(s4));//false
		
		
		String a1="Kohli";
		String a2="Kohli";
		String a3= new String("Kohli");
		String a4= new String("Kohli");
		
		System.out.println("------");
		
		System.out.println(a1==a2);//true
		System.out.println(a1==a3);//false
		System.out.println(a3==a4);
		
		
		String x="Testing";
		String y="testing";
		
		System.out.println(x.equals(y));//false
		System.out.println(x.equalsIgnoreCase(y));//true
		
		
		
	}

}
