package Case1;

public class Doctor extends Person {

    private String doctorID;
    private String department;

    public Doctor(String personID, String fullName, int age, String gender,
                  String location, String contactNumber,
                  String doctorID, String department) {
        super(personID, fullName, age, gender, location, contactNumber);
        this.doctorID = doctorID;
        this.department = department;
    }

    public void seePatientDetails(Patient patient) {
        System.out.println("\n--- Viewing Patient Details ---");
        patient.showDetails(); 
    }


    public Treatment prescribeTreatment(String treatmentID, String treatmentType, String details) {
        System.out.println("Treatment has been prescribed.");
        return new Treatment(treatmentID, treatmentType, details);
    }


    public void showDoctorInfo() {
        System.out.println("\n--- Doctor Details ---");
        System.out.println("Doctor ID: " + doctorID);
        System.out.println("Department: " + department);
        showDetails(); 
    }

	public String getName() {
		return null;
	}
}
