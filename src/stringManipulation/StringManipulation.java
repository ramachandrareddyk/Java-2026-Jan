package stringManipulation;

public class StringManipulation {

	public static void main(String[] args) {
		
		String str="hi this is my first java programe";
		
		int len=str.length();
		System.out.println(len);
		System.out.println(str.length());
		
		System.out.println("Li= "+0);//0
		System.out.println("Hi= "+(str.length()-1));//32
		
		System.out.println(str.charAt(0));//h
		System.out.println(str.charAt(5));//i
		System.out.println(str.charAt(32));//e
		//System.out.println(str.charAt(33));//SINOB
		//System.out.println(str.charAt(-1));//SINOB
		
		
		System.out.println(str.indexOf('h'));//0
		System.out.println(str.indexOf('i'));//1
		
		System.out.println(str.indexOf('i',str.indexOf('i')+1));
		
		int p1=str.indexOf('i',str.indexOf('i')+1);
		System.out.println(str.indexOf('i',p1+1));
		
		System.out.println(str.indexOf("java"));
		
		System.out.println(str.indexOf("pythin"));
		
		//trim
		String t1="     Hello Java      ";
		System.out.println(t1);
		System.out.println(t1.trim());
		
		//lower case to uppercase
		
		String s1="HELLO JAVA";
		System.out.println(s1);
		System.out.println(s1.toLowerCase());
		
		
		
		String s2="selenium automation";
		System.out.println(s2);
		System.out.println(s2.toUpperCase());
		
		String s3="AUTOMation Testing";
		System.out.println(s3.toLowerCase());//
		System.out.println(s3.toUpperCase());//
		
		
		//replace
		String date="01-01-2026";//   01/01/2026
		System.out.println(date);
		System.out.println(date.replace("-", "/"));
		
		String y="   Test Automation    ";
		System.out.println(y);
		System.out.println(y.replace(" ", ""));
		
		//contains
		String test="I loave java";
		System.out.println(test.contains("java"));
		System.out.println(test.contains("Java"));
		
		//Split
		
		String lang="Java_python_C#_Ruby_JavaScript";
		String lg[]=lang.split("_");
		System.out.println(lg[0]);
		for(String e:lg) {
			System.out.println(e);
		}

	}

}
