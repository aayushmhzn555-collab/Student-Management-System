package Case1;

public class Patient extends Person {

    private String patientID;

    // Constructor
    public Patient(String personID, String fullName, int age, String gender,
                   String location, String contactNumber, String patientID) {
        super(personID, fullName, age, gender, location, contactNumber);
        this.patientID = patientID;
    }

    // Book an appointment with a doctor
    public Appointment bookAppointment(Doctor doctor, String appointmentID, String date, String time) {
        Appointment appointment = new Appointment(appointmentID, date, time, this, doctor);
        System.out.println("Appointment booked successfully.");
        return appointment;
    }

    // Get patient ID
    public String getPatientID() {
        return patientID;
    }

	public String getName() {
		// TODO Auto-generated method stub
		return null;
	}
}
