package Case1;

public class Appointment {

    private String id;
    private String date;
    private String time;
    private Patient patient;
    private Doctor doctor;

    // Constructor
    public Appointment(String id, String date, String time, Patient patient, Doctor doctor) {
        this.id = id;
        this.date = date;
        this.time = time;
        this.patient = patient;
        this.doctor = doctor;
    }

    // Reschedule the appointment
    public void reschedule(String newDate, String newTime) {
        this.date = newDate;
        this.time = newTime;
        System.out.println("Appointment has been rescheduled.");
    }

    // Cancel the appointment
    public void cancel() {
        System.out.println("Appointment has been cancelled.");
    }

    // View appointment details
    public void showDetails() {
        System.out.println("\n--- Appointment Details ---");
        System.out.println("Appointment ID: " + id);
        System.out.println("Date: " + date);
        System.out.println("Time: " + time);
        System.out.println("Patient: " + patient.getName());
        System.out.println("Doctor: " + doctor.getName());
    }

	public void viewAppointmentDetails() {
		// TODO Auto-generated method stub
		
	}
}
