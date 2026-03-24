package abstraction;

public class TestPage {

	public static void main(String[] args) {
	LoginPage lp= new LoginPage();
	Page lp1=new LoginPage(34);
	
	lp.title();
	lp.url();
	lp.loading();
	lp.login();
	
	//Page p= new Page();//we can't create the object for abstract class
	
	
	//top casting
	//child class object can be ferffered by parent calss
	Page p= new LoginPage();
	
	p.title();
	p.url();
	p.loading();
	
	

	}

}
