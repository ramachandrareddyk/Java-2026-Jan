package interfaceConcept;

public class TestHospital {

	public static void main(String[] args) {
		
		ApploHospital ap= new ApploHospital();
		
		System.out.println(ap.min_fee);
		
		ap.covidVaccination();//WHO
		ap.emergencyService();
		ap.physioService();
		ap.eyeServices();
		ap.entServices();
		ap.dentalService();
		ap.nuroService();
		ap.pediaServices();
		ap.cardioServices();
		ap.orthoServices();
		
		ap.medicalNews();
		ap.medicalRD();
		
		ap.sendMessageToAllCountries();
		
		USMedical us= new ApploHospital();
		us.covidVaccination();
		us.emergencyService();
		us.physioService();
		us.dentalService();
		us.oncologyService();
		
		
		

	}

}
