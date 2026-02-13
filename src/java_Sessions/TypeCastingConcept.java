package java_Sessions;

public class TypeCastingConcept {

	public static void main(String[] args) {
		
		//byte-->short-->int-->long
		
		byte b=10;
		
		short s=b;
		System.out.println(s);
		
		short s1=200;
		
		byte b1=(byte)s1;//-128 to 127
		//-128 to 127==256
		//loosing the data while converting
		//200-256=-56
		
		
		System.out.println(b1);//-56
		
		short s2=100;
		byte b2=(byte)s2;
		System.out.println(b2);//100
		
		byte b3=10;
		int i=b3;
		System.out.println(i);//10
		
		int i1=1000;
		byte b4=(byte)i1;
		//1000-256=744-256=488-256=232-256=-24
		System.out.println(b4);//-24
		
		int p=100;
		float f=p;
		System.out.println(f);//100.0
		
		float f1=12.33f;
		int p1=(int)f1;
		System.out.println(p1);//12
		
		int x=10000;
		double d=x;
		System.out.println(d);//10000.0
		
		char ch='a';
		int x1=ch;
		System.out.println(x1);//97
		
		int x2=100;
		char ch1=(char)x2;
		
		System.out.println(ch1);//d
		
		int y=1200;
		char cg=(char)y;//the max value is 127
		
		System.out.println(cg);
		
		char cg1='a';
		short ss=(short)cg1;
		System.out.println(ss);//97
		
		
		

	}

}
