public class Passenger {
    private String name;
    private int age;
    private String gender;
    private String contact;
    private String status;

    public Passenger(String name, int age, String gender, String contact, String status) {
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.contact = contact;
        this.status = status;
    }

    public String getName() { return name; }
    public int getAge() { return age; }
    public String getGender() { return gender; }
    public String getContact() { return contact; }
    public String getStatus() { return status; }

    public void setStatus(String status) {
        this.status = status;
    }

    public String toString() {
        return name + " | " + age + " | " + gender + " | " + contact + " | " + status;
    }
}
