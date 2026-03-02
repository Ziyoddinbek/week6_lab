public class Person1 {
    private String name;
    private String address;
    private String phoneNumber;
    private String emailAddress;

    public Person() {
        this.name = "";
        this.address = "";
        this.phoneNumber = "";
        this.emailAddress = "";
    }

    public Person(String name, String address, String phoneNumber, String emailAddress) {
        this.name = name;
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.emailAddress = emailAddress;
    }

    // Copy constructor
    public Person1(Person other) {
        this.name = other.name;
        this.address = other.address;
        this.phoneNumber = other.phoneNumber;
        this.emailAddress = other.emailAddress;
    }

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    public String getEmailAddress() { return emailAddress; }
    public void setEmailAddress(String emailAddress) { this.emailAddress = emailAddress; }

    @Override
    public boolean equals(Object obj) {
        if (obj == null || getClass() != obj.getClass())
            return false;

        Person other = (Person) obj;
        return name.equals(other.name) &&
                address.equals(other.address) &&
                phoneNumber.equals(other.phoneNumber) &&
                emailAddress.equals(other.emailAddress);
    }

    @Override
    public String toString() {
        return "Owner: " + name;
    }
}