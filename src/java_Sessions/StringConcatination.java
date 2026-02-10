package java_Sessions;

public class StringConcatination {

	public static void main(String[] args) {
		
		
		//String is class: default/predefined class in java
		
		String name="Peter";
		String num="10000";
		
		//String starts with upper case
		//String is the sequence of characters
		
		String x="Hello";
		String y="Selenium";
		
		System.out.println(x+y);
		System.out.println(x+" "+y);
		
		int a=100;
		int b=200;
		
		double c=12.33;
		double d=13.45;
		
		System.out.println(a+b);//300
		System.out.println(x+y);//HelloSelenium
		System.out.println(x+a);//Hello100
		System.out.println(a+x);//100Hello
		System.out.println(a+b+x+y);//300HelloSelenium
		
		System.out.println(x+y+a+b);//HelloSelenium100200
									//String+int=concatenation String
		System.out.println(x+y+(a+b));//HelloSelenium300
		System.out.println(a+b+x+y+a+b);//300HelloSelenium100200
		
		System.out.println(x+y+a+b+c+d);//HelloSelenium10020012.3313.45
		
		System.out.println(a+b+c+d+x+y);//325.78HelloSelenium
		
		System.out.println((a+b+x+y)+(a+b+c+d));//300HelloSelenium325.78
		
		System.out.println("The value of a "+a);
		System.out.println("The value of b "+b);
		System.out.println("The sum of a and b is: "+(a+b));
		
		
		char ch='a';
		String str="selenium";
		System.out.println(str+ch);//seleniuma
		
		char c1='a';
		char c2='b';
		
		System.out.println(c1);//a
		System.out.println(c1+c2);//97+98=195
		System.out.println(c2-c1);//98-97=1
		
		//in all the programing languages : char is reprasented in numbers
		//every character has corresponding number
		//ASCII: American Standerd code for information interchange
		//ASCII: 0 to 127
		
		
		//range:
		//a-z: 97 to 122
		//A-Z: 65 to 90
		//0-9: 48 to 57
		
		System.out.println('A'+'B');//65+66=131
		System.out.println(c1+c2+'0'+'A');//308
		System.out.println(str+c1+c2);//seleniumab
		System.out.println(str+(c1+c2));//selenium195
		
		System.out.println((byte)'a');
		System.out.println((byte)'0');
		System.out.println((byte)'@');
		System.out.println((byte)' ');
		
		System.out.println("--------");
		
		System.out.println('a'+0);
		System.out.println('0'+0);
		System.out.println('@'+0);
		System.out.println(' '+0);
		
		System.out.println("System"+ 's');//Systems
		
		System.out.println('a'+'c'+'0'+'9'+"Hello"+'a'+'b');//301Helloab
		
		boolean flag=true;
		String z="Yes";
		
		System.out.println(flag+z);//trueYes
		
		
		
		
	

	}

}
