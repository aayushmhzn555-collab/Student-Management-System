package Case1;

public class Treatment {

    private String id;
    private String treatmentType;
    private String details;

    public Treatment(String id, String treatmentType, String details) {
        this.id = id;
        this.treatmentType = treatmentType;
        this.details = details;
    }

    public void updateDetails(String newDetails) {
        this.details = newDetails;
    }

    public void showTreatmentInfo() {
        System.out.println("\n--- Treatment Information ---");
        System.out.println("ID: " + id);
        System.out.println("Type: " + treatmentType);
        System.out.println("Details: " + details);
    }
}
