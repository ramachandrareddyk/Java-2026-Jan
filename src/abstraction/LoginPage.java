package abstraction;

public class LoginPage extends Page{
	
	public LoginPage() {
		super();
		System.out.println("COnst....1");
	}
	
	public LoginPage(int a) {
		super(24);
		
		System.out.println("COnst....1");
	}

	@Override
	public void title() {
		
		System.out.println("Login page title");
	}

	@Override
	public void url() {
		
		System.out.println("Login page URL");
	}
	
	public void loading() {
		System.out.println("Page is loding in 30 secs");
	}

	@Override
	public void test() {
		// TODO Auto-generated method stub
		
	}
	
	

}
