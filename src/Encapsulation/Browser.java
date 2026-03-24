package Encapsulation;

public class Browser {
	
	
	public void launchBrowser(String browserName) {
		
		browserVersion();
		checkBrowserCoockies();
		deleteHistory();
		System.out.println("Launch chrome browser");
		
	}
	
	
	private void browserVersion() {
		System.out.println("Check browser version");
	}
	
	private void checkBrowserCoockies() {
		System.out.println("check browser coockies");
	}
	
	private void deleteHistory() {
		System.out.println("Delete history");
	}

}
