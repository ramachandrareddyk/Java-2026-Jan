package DynamicArray;

import java.lang.reflect.Array;
import java.util.ArrayList;

public class ArrayListConcept {

	public static void main(String[] args) {
		
		//row type of AL
		ArrayList ar= new ArrayList();
		
		System.out.println(ar.size());//0
		
		ar.add(100);//0
		ar.add(200);//1
		ar.add(300);//2 1
		ar.add(400);//3 2
		
		System.out.println("Low index"+0);
		System.out.println("Hi index"+(ar.size()-1));//4-1=3
		
		System.out.println(ar.size());//4
		
		System.out.println(ar.get(0));//100
		
		//System.out.println(ar.get(4));//IndexOutOfBoundsException
		
		System.out.println(ar.get(1));//200
		
		ar.remove(1);
		System.out.println(ar.get(1));//300
		
		System.out.println(ar.size());//3
		
		System.out.println(ar);
		
		for(int i=0;i<ar.size();i++) {
			System.out.println(ar.get(i));
		}
		
		//enhanced for loop/for each loop
		//for()
		
		ArrayList ls= new ArrayList();// 0 1 2 3 4....
		ls.add("Testing");
		ls.add(100);
		ls.add(12.67);
		ls.add('M');
		ls.add(true);
		
		System.out.println(ls);
		
		//Arraylist with generics:
		
		ArrayList<Integer>numberList= new ArrayList<Integer>();
		
		numberList.add(100);
		numberList.add(200);
		
		for(Integer e:numberList) {
			System.out.println(e);
		}
		System.out.println("----------");
		
		ArrayList<Double>pricelist= new ArrayList<Double>();
		
		pricelist.add(56.7);
		pricelist.add(100.7);
		pricelist.add(789.79);
		pricelist.add(346.45);
		
		for(Double d:pricelist) {
			System.out.println(d);
		}
		System.out.println("-----using for loop-----");
		for(int i=0;i<pricelist.size();i++) {
			System.out.println(pricelist.get(i));
		}
		
		ArrayList<String>browserList= new ArrayList<String>();
		browserList.add("Chrome");
		browserList.add("Safari");
		browserList.add("FireFox");
		
		for(String s:browserList) {
			System.out.println(s);
			if(s.equals("Safari")) {
				System.out.println("Eneter URL");
				break;
			}
		}
		
		System.out.println("----------");
		
		ArrayList<Object> studentData= new ArrayList<Object>();
		studentData.add("Mahesh");
		studentData.add(100000.89);
		studentData.add(456);
		studentData.add('M');
		studentData.add(true);
		
		System.out.println(studentData);
		
		for(Object o:studentData) {
			System.out.println(o);
		}
		
		System.out.println("======");
		ArrayList<String>data= new ArrayList<String>();
		
		data.add("Testing");
		data.add("Selenium");
		data.add("Testing");
		data.add("Java");
		data.add("Testing");
		
		System.out.println(data);
		
	}

}
