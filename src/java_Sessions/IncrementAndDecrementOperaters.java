package java_Sessions;

public class IncrementAndDecrementOperaters {

	public static void main(String[] args) {
		
//		int x=10;
//		x=x+1;
//		System.out.println(x);
//		
//		x=x-1;
//		System.out.println(x);
//		
//		// ++  and --
//		
//		//1. Post Increment
//		
//		int a=1;
//		int b=a++;
//		
//		System.out.println(a);//2
//		System.out.println(b);//1
//		
//		int c=-98;
//		int d=c++;
//		System.out.println(c);//-97
//		System.out.println(d);//-98
//		
//		int e=0;
//		int f=e++;
//		System.out.println(e);//1
//		System.out.println(f);//0
//		
//		//2. pre increment
//		int g=1;
//		int h=++g;
//		System.out.println(g);//2
//		System.out.println(h);//2
//		
//		int i=-100;
//		int j=++i;
//		System.out.println(i);//-99
//		System.out.println(j);//-99
//		
//		int k=49;
//		int l=++k;
//		System.out.println(k);//50
//		System.out.println(l);//50
//		
//		
//		//3. Post Decrement
//		int m=2;
//		int n=m--;
//		System.out.println(m);
//		System.out.println(n);
//		
//		int o=-98;
//		int p=o--;
//		System.out.println(o);//-99
//		System.out.println(p);//-98
//		
//		int num=100;
//		int num1=num--;
//		System.out.println(num);//99
//		System.out.println(num1);//100
//		
//		//4. pre Decrement
//		int v=2;
//		int u=--v;
//		
//		System.out.println(v);//1
//		System.out.println(u);//1
//		
//		int z=-99;
//		int y=--z;
//		
//		System.out.println(z);//-100
//		System.out.println(y);//-100
//		System.out.println("---------");
//		
//		int fee=1000;
//		System.out.println(fee++);//1000
//		System.out.println(fee);//1001
//		
//		int total=100;
//		System.out.println(++total);
//		System.out.println(total);
		
		int a=11;
		int b=22;
		
		int c=a + b + a++ + b++ + ++a + ++b;
		//11+22+11+22+13+24
		System.out.println(c);
		
		int i=0;
		int j=i++ - --i + ++i - i--;
		
		System.out.println("j="+j);
		
		int m=0;
		int n=0;
		int p=--m * --n * m-- * n--;
		System.out.println("p="+p);
		
		//int x=11++;
		//System.out.println();
		
		int d=100;
		
		int e=0;
		
		int f= d++ - e + e-- -d-- * --d + --e;
		System.out.println("f="+f);
		
		int y=0;
		int z=0;
		
		int x=y++ + z++ + ++y - ++z + y++ * z++ + y++/z++;
		System.out.println("x="+x);
		
		
		

	}

}
