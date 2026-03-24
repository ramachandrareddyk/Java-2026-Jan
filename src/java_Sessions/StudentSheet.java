package java_Sessions;

public class StudentSheet {

	public static void main(String[] args) {
		
		StudentSheet st= new StudentSheet();
		
		int marks= st.getStudentMarks("ravi");
		
		System.out.println(marks);
		if(marks>500) {
			System.out.println("Grade B");
		}
		

	}
	
	public int getStudentMarks(String name) {
		System.out.println("Student name is : "+name);
		
		switch(name) {
		
		case "priya":
			return 970;
		//	break;
		case "ravi":
			return 650;
		case "mahesh":
			return 867;
		default:
			System.out.println("plz pass the correct student name "+name);
			return -1;
		
		
		}
		
	}

}
