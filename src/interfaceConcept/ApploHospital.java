package interfaceConcept;

public class ApploHospital extends Medical implements USMedical,UKMedical,IndiaMedical{

	@Override
	public void covidVaccination() {
		System.out.println("Appolo---covidVaccination");
		
	}

	@Override
	public void cardioServices() {
		System.out.println("Appolo---cardioServices");
		
	}

	@Override
	public void orthoServices() {
		System.out.println("Appolo---orthoServices");
		
	}

	@Override
	public void nuroService() {
		System.out.println("Appolo---nuroService");
		
	}

	@Override
	public void eyeServices() {
	System.out.println("Appolo---eyeServices");
		
	}

	@Override
	public void entServices() {
		System.out.println("Appolo---entServices");
		
	}

	@Override
	public void pediaServices() {
		System.out.println("Appolo----pediaServices");
		
	}

	@Override
	public void physioService() {
		System.out.println("Appolo---physioService");
		
	}

	@Override
	public void dentalService() {
		System.out.println("Appolo----dentalService");
		
	}

	@Override
	public void oncologyService() {
		System.out.println("Appolo----oncologyService");
		
	}

	@Override
	public void emergencyService() {
		System.out.println("Appolo----emergencyService");
		
	}

	@Override
	public void sendMessageToAllCountries() {
		System.out.println("Reced message from all countries");
		
	}
	
//	default void medicalInsurence() {
//		System.out.println("US ---Medical insurence");
//	}

}
