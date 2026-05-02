package localTeamProject;
/**
 * Abstract parent class representing a person in the hospital system
 * INHERITANCE: Parent class for Patient and Staff
 * PERSON 1 RESPONSIBILITY
 */
public abstract class Person {
    private String id;
    private String name;
    private String phoneNumber;
    private String email;

    public Person(String id, String name, String phoneNumber, String email) {
        this.id = id;
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.email = email;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * POLYMORPHISM: Abstract method to be implemented by subclasses
     */
    public abstract String getDetails();

    /**
     * POLYMORPHISM: Abstract method for role description
     */
    public abstract String getRole();

    @Override
    public String toString() {
        return "ID: " + id + 
             "\nName: " + name +
             "\nPhone: " + phoneNumber + 
             "\nEmail: " + email;
    }
}
