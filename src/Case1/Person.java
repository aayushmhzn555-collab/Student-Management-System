package Case1;

public class Person {

    protected String id;
    protected String fullName;
    protected int age;
    protected String gender;
    protected String location;
    protected String contactNumber;

    public Person(String id, String fullName, int age, String gender,
                  String location, String contactNumber) {
        this.id = id;
        this.fullName = fullName;
        this.age = age;
        this.gender = gender;
        this.location = location;
        this.contactNumber = contactNumber;
    }
    public void showDetails() {
        System.out.println("Person ID: " + id);
        System.out.println("Name: " + fullName);
        System.out.println("Age: " + age);
        System.out.println("Gender: " + gender);
        System.out.println("Location: " + location);
        System.out.println("Contact No: " + contactNumber);
    }
}

