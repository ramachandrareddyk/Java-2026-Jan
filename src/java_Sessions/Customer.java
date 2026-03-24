package java_Sessions;

public class Customer {

	public int getCustomerBill(String custName) {
		System.out.println("Customer name is : "+custName);
		
		int bill=-1;
		if(custName.equals("tom")) {
			return 5600;
		}else if(custName.equals("peter")) {
			return 6000;
		}else if(custName.equals("mike")) {
			return 8000;
		}else {
			return -1;
		}
	}

	public static void main(String[] args) {
		Customer c= new Customer();
		int bill=c.getCustomerBill("Manoj");
		System.out.println(bill);
		
		if(c.getCustomerBill("tom")<=10000) {
			System.out.println("Hello Customer");
		}else {
			System.out.println("Hay customer");
		}
	}

}
