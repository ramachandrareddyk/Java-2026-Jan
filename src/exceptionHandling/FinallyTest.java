package exceptionHandling;

public class FinallyTest {
	
	
	public static int getMarks(String StudentName) {
		System.out.println("Get Marks for :"+StudentName);
		
		if(StudentName.equals("Rahul")) {
			
			try {
				int i=9/3;
				return 45;
			}catch (Exception e) {
				return 67;
			}
				finally {
				return 75;
			}
			
		}else if(StudentName.equals("Mounika")){
			return 99;
		}else {
			return 0;
		}
	}

	public static void main(String[] args) {
		int marks=getMarks("Rahul");
		System.out.println(marks);

	}

}
