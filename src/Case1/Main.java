package Case1;

public class Main {

    public static void main(String[] args) {

        Doctor doctor = new Doctor("D200", "Dr. Sharma", 50, "Female", "Bhaktapur", "9801234567", "D20", "Neurology");

   
        Patient patient = new Patient("PT300", "Aayush", 30, "Male", "Kathmandu", "9812345678", "PT30");

   
        Appointment appointment = patient.bookAppointment(doctor, "A10", "2026-02-15", "2:30 PM");

        appointment.viewAppointmentDetails();
    }
}
