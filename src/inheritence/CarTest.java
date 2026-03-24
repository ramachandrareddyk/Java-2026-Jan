package inheritence;

public class CarTest {

	public static void main(String[] args) {
		BMW b= new BMW();
		
		b.start();
		
		b.applyBreak();
		
		b.autoCarPark();
		
		BMW_X2 x= new BMW_X2();
		
		x.start();
		x.start();
		x.autoCarPark();
		x.fuelPetorl();
		
		

	}

}
